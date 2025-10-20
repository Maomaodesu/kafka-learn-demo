package cn.j3code.order.service.impl;

import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.common.lock.DistributedLockTemplate;
import cn.j3code.common.pay.ali.AliPay;
import cn.j3code.common.pay.ali.MyAliPayConfig;
import cn.j3code.config.constant.CallbackUrlConstants;
import cn.j3code.config.enums.*;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.request.*;
import cn.j3code.config.util.MyTransactionTemplate;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.util.SnowFlakeUtil;
import cn.j3code.config.vo.feign.commodity.CommodityVO;
import cn.j3code.config.vo.feign.coupon.CheckCouponVO;
import cn.j3code.config.vo.feign.merchant.MerchantFeignInfoVO;
import cn.j3code.config.vo.feign.order.OrderPanelVO;
import cn.j3code.config.vo.feign.payconfig.AliPayConfigVO;
import cn.j3code.order.api.v1.request.OrderEvaluateRequest;
import cn.j3code.order.api.v1.request.OrderPageQuery;
import cn.j3code.order.api.v1.vo.BuyCommodityInfoVO;
import cn.j3code.order.api.v1.vo.MerchantOrderVO;
import cn.j3code.order.api.v1.vo.UserOrderVO;
import cn.j3code.order.client.feign.*;
import cn.j3code.order.mapper.CommodityOrderMapper;
import cn.j3code.order.po.CommodityOrder;
import cn.j3code.order.service.CommodityOrderService;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.ApplicationContext;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.math.MathContext;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author J3code
 * @description 针对表【sb_commodity_order】的数据库操作Service实现
 * @createDate 2023-07-22 16:19:11
 */
@Slf4j
@AllArgsConstructor
@Service
public class CommodityOrderServiceImpl extends ServiceImpl<CommodityOrderMapper, CommodityOrder>
        implements CommodityOrderService {

    private final AliPay aliPay;
    private final MyAliPayConfig myAliPayConfig;
    private final TransactionTemplate transactionTemplate;
    private final DistributedLockTemplate distributedLockTemplate;
    private final ApplicationContext applicationContext;
    private final CommodityFeignClient commodityFeignClient;
    private final MerchantPayConfigFeignClient merchantPayConfigFeignClient;

    private final MerchantFeignClient merchantFeignClient;
    private final RedisTemplate<String, Object> redisTemplate;
    private final CommodityCommentFeignClient commodityCommentFeignClient;
    private final CouponFeignClient couponFeignClient;

    @Override
    public BuyCommodityInfoVO buyCommodity(Long commodityId, String offsetCode) {
        // 在用户级别进行上锁，确保同一时刻，一个用户只能购买一个商品
        return applicationContext.getBean(CommodityOrderServiceImpl.class)
                .lockBuyCommodity(SecurityUtil.getUserId(), commodityId, offsetCode);
    }


    @DistributedLock(key = "lockBuyCommodity-{1}-{2}")
    public BuyCommodityInfoVO lockBuyCommodity(Long userId, Long commodityId, String offsetCode) {
        // 获取商品
        List<CommodityVO> commodityVOList = commodityFeignClient.getCommodityListByIds(new Long[]{commodityId});
        if (CollectionUtils.isEmpty(commodityVOList)) {
            throw new SysException(SysExceptionEnum.NOT_DATA_ERROR);
        }
        CommodityVO commodity = commodityVOList.get(0);

        // 校验商家状态
        MerchantFeignInfoVO merchant = merchantFeignClient.infoByMerchantId(commodity.getMerchantId());
        if (Boolean.FALSE.equals(MerchantStatusEnum.VALIDITY.equals(merchant.getStatus()))) {
            throw new SysException("该商品的商家状态异常，暂无法购买！");
        }

        // 获取商品对应的商户的支付配置
        List<AliPayConfigVO> aliPayConfigVOList = merchantPayConfigFeignClient.getAliPayConfigListByIds(new Long[]{commodity.getMerchantId()});
        if (CollectionUtils.isEmpty(commodityVOList)) {
            throw new SysException("该商户配置信息不全，暂无法购买！");
        }
        AliPayConfigVO aliPayConfig = aliPayConfigVOList.get(0);

        // 查询订单
        CommodityOrder order = lambdaQuery()
                .eq(CommodityOrder::getUserId, userId)
                .eq(CommodityOrder::getCommodityId, commodityId)
                .one();

        CheckCouponVO checkCouponResult = null;
        // 核验抵消券
        if (StringUtils.isNotBlank(offsetCode)) {
            CheckCouponRequest checkCouponRequest = new CheckCouponRequest();
            checkCouponRequest.setCommodityId(commodityId);
            checkCouponRequest.setOffsetCode(offsetCode);
            checkCouponRequest.setUserId(SecurityUtil.getUserId());
            if (Objects.nonNull(order)) {
                checkCouponRequest.setOrderNumber(order.getOrderNumber());
            }
            checkCouponResult = couponFeignClient.checkCouponOffsetCode(checkCouponRequest);
            if (Boolean.FALSE.equals(checkCouponResult.getResult())) {
                // 抵消码核验不通过
                throw new SysException(checkCouponResult.getMessage());
            }
        }

        // 订单编号
        String orderNumber = SnowFlakeUtil.getId().toString();

        if (Objects.isNull(order)) {
            // 订单不存在，表示从未购买过
            CommodityOrder newOrder = new CommodityOrder();
            newOrder.setUserId(userId);
            newOrder.setMerchantId(commodity.getMerchantId());
            newOrder.setCommodityId(commodity.getId());
            newOrder.setOrderNumber(orderNumber);
            newOrder.setOffsetCode(offsetCode);
            newOrder.setCallbackUrl(CallbackUrlConstants.ALI_CALLBACK_BUY_COMMODITY_URL);
            newOrder.setMoney(computePrice(commodity, checkCouponResult));
            if (StringUtils.isNotBlank(offsetCode)) {
                newOrder.setMoneyExplain(String.format("原价：%s，优惠券抵扣(超过原价则 0.1 元购)：%s", commodity.getPrice(), checkCouponResult.getMoney()));
            }
            newOrder.setPayStatus(PayStatusEnum.NOT_PAY);
            newOrder.setPayType(PayTypeEnum.ALI_PAY);
            // 设置 支付二维码
            createQrCode(newOrder, commodity, aliPayConfig);

            // 更改抵消码状态
            final var codeStatusRequest = new UpdateOffsetCodeStatusRequest();
            if (StringUtils.isNotBlank(offsetCode)) {
                codeStatusRequest.setCouponId(checkCouponResult.getCouponId());
                codeStatusRequest.setOffsetCode(newOrder.getOffsetCode());
                codeStatusRequest.setOrderNumber(newOrder.getOrderNumber());
                codeStatusRequest.setCouponLogStatus(CouponLogStatusEnum.IN_USE);
            }

            MyTransactionTemplate.execute(transactionTemplate, accept -> {
                // 保存订单信息
                save(newOrder);

                if (StringUtils.isNotBlank(offsetCode)) {
                    // 更改抵消码状态
                    couponFeignClient.updateOffsetCodeStatus(codeStatusRequest);
                }

                // 向 redis 中 set 商户的支付宝公钥
                setRedisAlipayPublicKey(newOrder, aliPayConfig);
            }, "获取支付二维码失败！");

            return createBuyCommodityInfo(newOrder, commodity);
        }

        // 存在订单

        if (PayStatusEnum.YES_PAY.equals(order.getPayStatus())) {
            // 已经购买过
            throw new SysException("你已购买过该商品，无需重复购买！");
        }

        // 虽然存在订单了,但是又传入了一个抵消码,以最新的为主,就得丢弃
        if (StringUtils.isNotBlank(offsetCode)) {
            order.setOffsetCode(offsetCode);
        }

        // 重新校验一下订单的抵消码状态
        Boolean moneyChange = Boolean.FALSE;
        if (StringUtils.isNotBlank(order.getOffsetCode())) {
            // 核验抵消券
            CheckCouponRequest checkCouponRequest = new CheckCouponRequest();
            checkCouponRequest.setCommodityId(commodityId);
            checkCouponRequest.setOffsetCode(order.getOffsetCode());
            checkCouponRequest.setUserId(SecurityUtil.getUserId());
            checkCouponRequest.setOrderNumber(order.getOrderNumber());
            checkCouponResult = couponFeignClient.checkCouponOffsetCode(checkCouponRequest);
            if (Boolean.FALSE.equals(checkCouponResult.getResult())) {
                // 抵消码核验不通过,此时订单价格归位,价格说明设置
                order.setMoney(commodity.getPrice());
                order.setMoneyExplain(checkCouponResult.getMessage());
                // 订单价格改变了,重新生成二维码
                moneyChange = Boolean.TRUE;
            } else {
                // 抵消码校验通过
                BigDecimal money = order.getMoney();
                order.setMoney(computePrice(commodity, checkCouponResult));
                if (money.compareTo(order.getMoney()) != 0) {
                    // 价格改变了
                    order.setMoneyExplain(String.format("原价：%s，优惠券抵扣(超过原价则 0.1 元购)：%s", commodity.getPrice(), checkCouponResult.getMoney()));
                    moneyChange = Boolean.TRUE;
                }
            }
        }

        if (Boolean.FALSE.equals(order.isExpired()) && Boolean.FALSE.equals(moneyChange)) {
            // 订单二维码未过期 且 订单价格未改变，直接返回
            return createBuyCommodityInfo(order, commodity);
        }

        // 订单二维码已过期或价格改变，重新申请
        order.setOrderNumber(orderNumber);
        // 设置 支付二维码
        createQrCode(order, commodity, aliPayConfig);

        // 更改抵消码状态
        final var codeStatusRequest = new UpdateOffsetCodeStatusRequest();
        if (StringUtils.isNotBlank(order.getOffsetCode())) {
            codeStatusRequest.setCouponId(checkCouponResult.getCouponId());
            codeStatusRequest.setOffsetCode(order.getOffsetCode());
            codeStatusRequest.setOrderNumber(order.getOrderNumber());
            codeStatusRequest.setCouponLogStatus(CouponLogStatusEnum.IN_USE);
        }

        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            // 更新订单信息
            updateById(order);

            if (StringUtils.isNotBlank(offsetCode)) {
                // 更改抵消码状态
                couponFeignClient.updateOffsetCodeStatus(codeStatusRequest);
            }

            // 向 redis 中 set 商户的支付宝公钥
            setRedisAlipayPublicKey(order, aliPayConfig);
        }, "获取支付二维码失败！");

        return createBuyCommodityInfo(order, commodity);
    }

    private BuyCommodityInfoVO createBuyCommodityInfo(CommodityOrder order, CommodityVO commodity) {
        BuyCommodityInfoVO vo = new BuyCommodityInfoVO();
        vo.setName(commodity.getName());
        vo.setMoney(order.getMoney());
        vo.setMoneyExplain(order.getMoneyExplain());
        vo.setOrderNumber(order.getOrderNumber());
        vo.setQrCode(order.getQrCode());
        return vo;
    }

    /**
     * 向 redis 中 set 商户的支付宝公钥
     *
     * @param order        订单
     * @param aliPayConfig 商户支付配置
     */
    private void setRedisAlipayPublicKey(CommodityOrder order, AliPayConfigVO aliPayConfig) {
        Duration duration = Duration.between(LocalDateTime.now(), order.getExpireTime());
        redisTemplate.opsForValue().set(
                SbUtil.alipayPublicKeyRedisKey(order.getOrderNumber()),
                aliPayConfig.getAlipayPublicKey(),
                duration.toMinutes(), TimeUnit.MINUTES);
    }

    private void createQrCode(CommodityOrder order, CommodityVO commodity, AliPayConfigVO aliPayConfig) {
        try {
            order.setQrCode(
                    aliPay.getCode(myAliPayConfig.createAlipayClient(aliPayConfig.getAppId(), aliPayConfig.getPrivateKey(), aliPayConfig.getAlipayPublicKey()),
                            order.getOrderNumber(),
                            commodity.getName(),
                            order.getMoney().toString(),
                            "",
                            order.getCallbackUrl()
                    )
            );
            order.setExpireTime(SbUtil.getQrCodeExpirationTime(null));
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String verifyPay(String orderNumber) {
        CommodityOrder order = Objects.requireNonNull(lambdaQuery()
                .eq(CommodityOrder::getOrderNumber, orderNumber)
                .one(), "订单不存在！");

        if (PayStatusEnum.NOT_PAY.equals(order.getPayStatus())) {
            throw new SysException("未支付或网络原因，稍后再刷新！");
        }

        // 获取商品
        List<CommodityVO> commodityVOList = commodityFeignClient.getCommodityListByIds(new Long[]{order.getCommodityId()});
        if (CollectionUtils.isEmpty(commodityVOList)) {
            throw new SysException(SysExceptionEnum.NOT_DATA_ERROR);
        }
        CommodityVO commodity = commodityVOList.get(0);

        // 已支付，返回商品内容
        return commodity.getContent();
    }

    @Override
    public void checkCommodityOrderStatus() {
        // 获取未过期的未支付订单
        List<CommodityOrder> commodityOrderList = lambdaQuery()
                .eq(CommodityOrder::getPayStatus, PayStatusEnum.NOT_PAY)
                .ge(CommodityOrder::getExpireTime, LocalDateTime.now())
                .list();

        if (CollectionUtils.isEmpty(commodityOrderList)) {
            return;
        }
        // 获取商品支付配置信息
        Map<Long, AliPayConfigVO> aliPayConfigMap = merchantPayConfigFeignClient
                .getAliPayConfigListByIds(commodityOrderList.stream().map(CommodityOrder::getMerchantId).toArray(Long[]::new))
                .stream().collect(Collectors.toMap(AliPayConfigVO::getMerchantId, item -> item));

        commodityOrderList.stream().collect(Collectors.groupingBy(CommodityOrder::getMerchantId)).forEach((merchantId, list) -> {
            // 根据商户支付信息生成阿里支付客户端
            AliPayConfigVO aliPayConfig = aliPayConfigMap.get(merchantId);
            AlipayClient alipayClient = myAliPayConfig.createAlipayClient(aliPayConfig.getAppId(), aliPayConfig.getPrivateKey(), aliPayConfig.getAlipayPublicKey());

            // 循环处理订单
            for (CommodityOrder commodityOrder : list) {
                try {
                    if (!"TRADE_SUCCESS".equals(aliPay.tradeQuery(alipayClient, commodityOrder.getOrderNumber()))) {
                        // 非成功状态，下一个
                        continue;
                    }
                } catch (AlipayApiException e) {
                    log.info("定时任务处理订单状态失败：orderId={}", commodityOrder.getId(), e);
                }
                // 订单为成功状态，修改相关数据
                applicationContext.getBean(CommodityOrderServiceImpl.class).doBuyCommoditySuccess(commodityOrder.getOrderNumber());
            }

        });
    }


    @Override
    public void buyCommoditySuccess(HttpServletRequest request, HttpServletResponse response) {
        log.info("支付宝支付成功回调...开始");
        aliPay.payCallback(redisTemplate, request, response, orderNumber -> {
            Boolean execute = applicationContext.getBean(CommodityOrderServiceImpl.class).doBuyCommoditySuccess(orderNumber);
            log.info("支付宝支付成功回调...结束");
        });
    }


    @DistributedLock(key = "doBuyCommoditySuccess-{1}")
    public Boolean doBuyCommoditySuccess(String orderNumber) {
        CommodityOrder order = lambdaQuery()
                .eq(CommodityOrder::getOrderNumber, orderNumber)
                .one();

        if (Objects.isNull(order)) {
            return Boolean.FALSE;
        }

        // 订单已被修改，结束
        if (PayStatusEnum.YES_PAY.equals(order.getPayStatus())) {
            return Boolean.TRUE;
        }

        // 修改订单状态
        CommodityOrder updateOrder = new CommodityOrder();
        updateOrder.setId(order.getId());
        updateOrder.setPayStatus(PayStatusEnum.YES_PAY);
        // 生成用户和商品的映射关系
        UserCommodityRequest userCommodity = new UserCommodityRequest();
        userCommodity.setUserId(order.getUserId());
        userCommodity.setMerchantId(order.getMerchantId());
        userCommodity.setCommodityId(order.getCommodityId());
        userCommodity.setMoney(order.getMoney());


        final var codeStatusRequest = new UpdateOffsetCodeStatusRequest();
        codeStatusRequest.setOrderNumber(order.getOrderNumber());
        codeStatusRequest.setCouponLogStatus(CouponLogStatusEnum.END_USE);

        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            updateById(updateOrder);
            // 调用 feign 接口，保存用户与商品的关联关系
            commodityFeignClient.addUserCommodityInfo(userCommodity);
            // 更改抵消码状态
            couponFeignClient.updateOffsetCodeStatus(codeStatusRequest);
        }, "购买商品成功，支付回调执行失败！");

        return Boolean.TRUE;
    }

    @Override
    public IPage<UserOrderVO> userOrderPage(OrderPageQuery query) {
        // 处理查询对象
        query.setUserId(Objects.requireNonNull(SecurityUtil.getUserId(), "登录人信息获取出错！"));
        Page<CommodityOrder> commodityOrderPage = new Page<>(query.getCurrent(), query.getSize());
        commodityOrderPage.addOrder(new OrderItem(SbUtil.xXTox_x(query.getColumn()), query.isAsc()));

        // 查询
        IPage<UserOrderVO> page = getBaseMapper().userOrderPage(commodityOrderPage, query);

        // 处理数据
        page.getRecords().forEach(item -> {
            item.setQrCode(null);
            item.setCallbackUrl(null);
        });
        return page;
    }

    @Override
    public IPage<MerchantOrderVO> merchantOrderPage(OrderPageQuery query) {
        // 处理查询对象
        query.setMerchantId(Objects.requireNonNull(SecurityUtil.getMerchantId(), "获取登录人商户信息出错！"));
        Page<CommodityOrder> commodityOrderPage = new Page<>(query.getCurrent(), query.getSize());
        commodityOrderPage.addOrder(new OrderItem(SbUtil.xXTox_x(query.getColumn()), query.isAsc()));

        // 查询
        IPage<MerchantOrderVO> page = getBaseMapper().merchantOrderPage(commodityOrderPage, query);

        // 处理数据
        page.getRecords().forEach(item -> {
            item.setQrCode(null);
            item.setCallbackUrl(null);
        });
        return page;
    }

    @Override
    public void orderEvaluate(OrderEvaluateRequest request) {
        CommodityOrder order = lambdaQuery()
                .eq(CommodityOrder::getUserId, SecurityUtil.getUserId())
                .eq(CommodityOrder::getId, request.getOrderId())
                .one();

        if (Objects.isNull(order)) {
            throw new SysException(SysExceptionEnum.NOT_DATA_ERROR);
        }

        if (Boolean.FALSE.equals(PayStatusEnum.YES_PAY.equals(order.getPayStatus()))) {
            throw new SysException("未支付订单，不可评价！");
        }

        if (order.getEvaluate()) {
            throw new SysException("订单不可重复评价！");
        }
        String lockKey = String.format("orderEvaluate-%s-%s", SecurityUtil.getUserId(), request.getOrderId());

        // 分布式锁的一个执行模板，被代码包裹住的逻辑，同一时刻只能处理一个请求
        distributedLockTemplate.execute(lockKey, () -> {
            CommodityOrder newOrder = lambdaQuery()
                    .eq(CommodityOrder::getUserId, SecurityUtil.getUserId())
                    .eq(CommodityOrder::getId, request.getOrderId())
                    .one();
            if (newOrder.getEvaluate()) {
                throw new SysException("订单不可重复评价！");
            }
            CommodityOrder updateOrder = new CommodityOrder();
            updateOrder.setId(request.getOrderId());
            updateOrder.setEvaluate(Boolean.TRUE);

            AddCommodityCommentRequest commentRequest = new AddCommodityCommentRequest();
            commentRequest.setUserId(SecurityUtil.getUserId());
            // 注意这个条目是，订单对应的商品id，我们是通过订单对商品进行评价
            commentRequest.setItemId(order.getCommodityId());
            commentRequest.setMerchantId(order.getMerchantId());
            commentRequest.setContent(request.getContent());

            MyTransactionTemplate.execute(transactionTemplate, accept -> {
                // 修改订单
                updateById(updateOrder);
                // 调用远程，添加评论
                commodityCommentFeignClient.add(commentRequest);
            }, "服务出错，评价失败！");
        });
    }

    @Override
    public void deleteOrderEvaluate(Long orderId) {
        CommodityOrder order = lambdaQuery()
                .eq(CommodityOrder::getUserId, SecurityUtil.getUserId())
                .eq(CommodityOrder::getId, orderId)
                .one();

        if (Objects.isNull(order)) {
            throw new SysException(SysExceptionEnum.NOT_DATA_ERROR);
        }

        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            // 修改订单
            boolean update = lambdaUpdate()
                    .set(CommodityOrder::getEvaluate, Boolean.FALSE)
                    .eq(CommodityOrder::getUserId, SecurityUtil.getUserId())
                    .eq(CommodityOrder::getId, orderId)
                    .update();
            if (update) {
                // 调用远程，删除评论
                commodityCommentFeignClient.delete(order.getCommodityId(), SecurityUtil.getUserId());
            }
        }, "服务出错，删除评价失败！");
    }

    @Override
    public OrderPanelVO orderPanelData(OrderPanelRequest request) {
        OrderPanelVO orderPanelVO = new OrderPanelVO();
        orderPanelVO.setOrderNumber(
                lambdaQuery()
                        .eq(CommodityOrder::getMerchantId, request.getMerchantId())
                        .ge(CommodityOrder::getCreateTime, request.getStartTime())
                        .lt(CommodityOrder::getCreateTime, request.getEndTime().plusDays(1))
                        .count().intValue()
        );

        List<CommodityOrder> list = lambdaQuery()
                .select(CommodityOrder::getMoney)
                .eq(CommodityOrder::getMerchantId, request.getMerchantId())
                .eq(CommodityOrder::getPayStatus, PayStatusEnum.YES_PAY)
                .ge(CommodityOrder::getCreateTime, request.getStartTime())
                .lt(CommodityOrder::getCreateTime, request.getEndTime().plusDays(1))
                .list();

        orderPanelVO.setPayYesOrderNumber(list.size());

        double sum = list.stream().mapToDouble(money -> money.getMoney().doubleValue()).sum();
        orderPanelVO.setTotalMoney(new BigDecimal(Double.toString(sum)));

        return orderPanelVO;
    }

    private BigDecimal computePrice(CommodityVO commodity, CheckCouponVO checkCouponResult) {
        if (Objects.isNull(checkCouponResult) || Objects.isNull(checkCouponResult.getMoney())) {
            return commodity.getPrice();
        }
        MathContext mathContext = new MathContext(2);
        BigDecimal decimal = commodity.getPrice().subtract(checkCouponResult.getMoney(), MathContext.DECIMAL32);

        if (decimal.compareTo(new BigDecimal("0")) > 0) {
            return decimal;
        }
        return new BigDecimal("0.1");
    }
}




