package cn.j3code.merchant.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.common.config.ParameterConfig;
import cn.j3code.common.pay.ali.AliPay;
import cn.j3code.common.pay.ali.MyAliPayConfig;
import cn.j3code.config.constant.CallbackUrlConstants;
import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.enums.MerchantStatusEnum;
import cn.j3code.config.enums.PayStatusEnum;
import cn.j3code.config.enums.PayTypeEnum;
import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.util.MyTransactionTemplate;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.util.SnowFlakeUtil;
import cn.j3code.config.vo.feign.merchant.MerchantFeignInfoVO;
import cn.j3code.config.vo.feign.user.UserVO;
import cn.j3code.merchant.api.v1.request.UpdateMerchantRequest;
import cn.j3code.merchant.api.v1.vo.MerchantVO;
import cn.j3code.merchant.api.v1.vo.OpenMerchantMoneyVO;
import cn.j3code.merchant.api.v1.vo.OpenMerchantQrCodeVO;
import cn.j3code.merchant.client.feign.UserFeignClient;
import cn.j3code.merchant.converter.MerchantConverter;
import cn.j3code.merchant.mapper.MerchantMapper;
import cn.j3code.merchant.po.Merchant;
import cn.j3code.merchant.po.MerchantBuyLog;
import cn.j3code.merchant.service.MerchantBuyLogService;
import cn.j3code.merchant.service.MerchantService;
import cn.j3code.merchant.util.MerchantSecurityUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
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
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class MerchantServiceImpl extends ServiceImpl<MerchantMapper, Merchant>
        implements MerchantService {

    private final MerchantConverter merchantConverter;
    private final ParameterConfig parameterConfig;
    private final MerchantBuyLogService merchantBuyLogService;
    private final AliPay aliPay;
    private final MyAliPayConfig myAliPayConfig;
    private final RedisTemplate<String, Object> redisTemplate;
    private final TransactionTemplate transactionTemplate;
    private final UserFeignClient userFeignClient;
    private final ApplicationContext applicationContext;


    @Override
    public MerchantVO info() {
        MerchantVO vo = new MerchantVO();
        Merchant merchant = getById(SecurityUtil.getUserId());
        if (Objects.isNull(merchant)) {
            // 用户不存在商户信息，也即没有开通
            vo.setExist(Boolean.FALSE);
            return vo;
        }
        // 返回商户信息
        vo = merchantConverter.converter(merchant);
        vo.setExist(Boolean.TRUE);
        return vo;
    }

    @Override
    public OpenMerchantMoneyVO openMerchantMoney(Integer year) {
        // 校验 year 的合理性
        if (Boolean.FALSE.equals(parameterConfig.getBuyYearSet().contains(year))) {
            throw new SysException(SysExceptionEnum.NOT_DATA_ERROR);
        }

        return new OpenMerchantMoneyVO()
                .setYear(year)
                .setNewMoney(SbUtil.calculateBuyMerchantMoney(year, parameterConfig.getExpense()))
                .setLodMoney(new BigDecimal(year * parameterConfig.getExpense()).setScale(2, RoundingMode.HALF_UP));
    }

    /**
     * 获取开通商户的支付二维码
     * 步骤：
     * 1、校验入参
     * 2、校验是否已经未支付记录
     * 2.1 存在：如果未过期，直接返回信息，过期则重新获取一次二维码，更新信息，返回结果
     * 2.2 不存在：走 3 的后续流程
     * 3、调用第三方，获取支付二维码
     * 4、创建未支付记录，保存数据库
     * 5、redis 存放 商户支付宝公钥
     * 6、返回页面结果
     *
     * @param year
     * @return
     */
    @Override
    public OpenMerchantQrCodeVO getOpenMerchantQrCode(Integer year) {
        // 加锁访问，防止用户重复请求，生成多个支付二维码
        return applicationContext.getBean(MerchantServiceImpl.class).getOpenMerchantQrCode(Objects.requireNonNull(SecurityUtil.getUserId(), "获取登入人信息失败！"), year);
    }

    @DistributedLock(key = "getOpenMerchantQrCode-{1}")
    public OpenMerchantQrCodeVO getOpenMerchantQrCode(Long userId, Integer year) {
        // 校验 year 的合理性
        if (Boolean.FALSE.equals(parameterConfig.getBuyYearSet().contains(year))) {
            throw new SysException(SysExceptionEnum.NOT_DATA_ERROR);
        }

        // 获取是否有未支付订单
        final MerchantBuyLog merchantBuyLog = merchantBuyLogService.lambdaQuery()
                .eq(MerchantBuyLog::getUserId, Objects.requireNonNull(SecurityUtil.getUserId(), "获取登入人信息失败！"))
                .eq(MerchantBuyLog::getPayStatus, PayStatusEnum.NOT_PAY)
                .one();

        // 订单编号
        String orderNumber = SnowFlakeUtil.getId().toString();

        if (Objects.nonNull(merchantBuyLog)) {
            /*
            未过期 && 开通年限一样
             */
            if (LocalDateTime.now().isBefore(merchantBuyLog.getQrCodeExpirationTime()) &&
                    year.equals(merchantBuyLog.getServiceYear())) {
                // 直接返回
                return initOpenMerchantQrCode(merchantBuyLog);
            }

            // 更新 qrcode
            merchantBuyLog.setOrderNumber(orderNumber);
            merchantBuyLog.setServiceYear(year);
            return updateQrCode(merchantBuyLog);
        }

        // 创建支付记录及获取二维码
        MerchantBuyLog newMerchantBuyLog = new MerchantBuyLog();
        newMerchantBuyLog.setUserId(Objects.requireNonNull(SecurityUtil.getUserId(), "获取登入人信息失败！"));
        newMerchantBuyLog.setOrderNumber(orderNumber);
        newMerchantBuyLog.setServiceYear(year);
        newMerchantBuyLog.setPayStatus(PayStatusEnum.NOT_PAY);
        newMerchantBuyLog.setPayType(PayTypeEnum.ALI_PAY);
        newMerchantBuyLog.setCallbackUrl(CallbackUrlConstants.ALI_CALLBACK_OPEN_MERCHANT_URL);
        createQrCode(newMerchantBuyLog);

        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            // 保存未支付订单
            merchantBuyLogService.save(newMerchantBuyLog);

            // 向 redis 中 set 支付宝公钥
            setRedisAlipayPublicKey(newMerchantBuyLog);
        }, "创建开通商户二维码或redis设置出错！");

        // 返回结果集
        return initOpenMerchantQrCode(newMerchantBuyLog);
    }

    @Override
    public void openMerchantSuccess(HttpServletRequest request, HttpServletResponse response) {
        log.info("支付宝支付成功回调...开始");
        aliPay.payCallback(redisTemplate, request, response, orderNumber -> {
            Boolean execute = applicationContext.getBean(MerchantServiceImpl.class).doOpenMerchantSuccess(orderNumber);
            log.info("支付宝支付成功回调...结束");
        });
    }

    @Override
    public MerchantVO verifyPay(String orderNumber) {
        MerchantBuyLog merchantBuyLog = merchantBuyLogService.lambdaQuery()
                .eq(MerchantBuyLog::getOrderNumber, orderNumber)
                .eq(MerchantBuyLog::getPayStatus, PayStatusEnum.YES_PAY)
                .one();

        if (Objects.isNull(merchantBuyLog)) {
            throw new SysException("未支付或网络原因，稍后再刷新！");
        }

        MerchantVO info = info();
        // 更新一下登录人信息
        updateLoginUserInfo(info);

        // 用户支付成功了，返回用户商户信息
        return info;
    }

    private void updateLoginUserInfo(MerchantVO info) {
        String loginRedisKey = SbUtil.loginRedisKey(SecurityUtil.getToken());
        // 判断 key 是否存在
        Object obj = redisTemplate.opsForValue().get(loginRedisKey);
        UserVO userVO = JSONObject.parseObject(obj.toString(), UserVO.class);
        if (Objects.nonNull(userVO.getMerchant()) && userVO.getMerchant() == 1) {
            return;
        }
        // 更新
        userVO.setMerchant(1);
        userVO.setMerchantId(info.getId());
        redisTemplate.opsForValue().set(loginRedisKey, JSON.toJSONString(userVO), ServerNameConstants.AUTH_KEY_EXPIRED_TIME);
    }

    @Override
    public void update(UpdateMerchantRequest request) {
        Merchant newMerchant = new Merchant();
        newMerchant.setId(MerchantSecurityUtil.getMerchantId());
        newMerchant.setHeadViewUrl(StringUtils.isBlank(request.getHeadViewUrl()) ? null : request.getHeadViewUrl());
        newMerchant.setIntro(StringUtils.isBlank(request.getIntro()) ? null : request.getIntro());
        newMerchant.setMerchantName(StringUtils.isBlank(request.getMerchantName()) ? null : request.getMerchantName());
        newMerchant.setMerchantType(StringUtils.isBlank(request.getMerchantType()) ? null : request.getMerchantType());
        newMerchant.setOther(StringUtils.isBlank(request.getOther()) ? null : request.getOther());
        newMerchant.setPhone(StringUtils.isBlank(request.getPhone()) ? null : request.getPhone());
        updateById(newMerchant);
    }

    @Override
    public void checkOpenMerchantOrderStatus() {
        List<MerchantBuyLog> merchantBuyLogList = merchantBuyLogService.lambdaQuery()
                .eq(MerchantBuyLog::getPayStatus, PayStatusEnum.NOT_PAY)
                .ge(MerchantBuyLog::getQrCodeExpirationTime, LocalDateTime.now())
                .list();

        if (CollectionUtils.isEmpty(merchantBuyLogList)) {
            return;
        }

        for (MerchantBuyLog merchantBuyLog : merchantBuyLogList) {
            try {
                String tradeQuery = aliPay.tradeQuery(myAliPayConfig.getAlipayClient(), merchantBuyLog.getOrderNumber());
                if (!"TRADE_SUCCESS".equals(tradeQuery)) {
                    continue;
                }
            } catch (AlipayApiException e) {
                throw new RuntimeException(e);
            }
            // 执行成功回调
            applicationContext.getBean(MerchantServiceImpl.class).doOpenMerchantSuccess(merchantBuyLog.getOrderNumber());
        }
    }

    /**
     * 用户支付了开通商户的金额，开始给他做一些后续处理
     * 1、修改订单状态
     * 2、创建商户，或者延长商户过期时间
     *
     * @param orderNumber 订单id
     * @return
     */
    @DistributedLock(key = "doOpenMerchantSuccess-{1}")
    public Boolean doOpenMerchantSuccess(String orderNumber) {
        // 获取支付记录
        MerchantBuyLog buyLog = merchantBuyLogService.lambdaQuery()
                .eq(MerchantBuyLog::getOrderNumber, orderNumber)
                .one();

        // 记录不存在 或者 已经支付
        if (Objects.isNull(buyLog) || PayStatusEnum.YES_PAY.equals(buyLog.getPayStatus())) {
            // 不处理
            return Boolean.FALSE;
        }

        Merchant lodMerchant = lambdaQuery()
                .eq(Merchant::getUserId, buyLog.getUserId())
                .one();

        if (Objects.nonNull(lodMerchant)) {
            // 续约就行
            if (MerchantStatusEnum.INVALID.equals(lodMerchant.getStatus())) {
                // 已经过期，所以过期时间是当前时间 + 开通年限
                lodMerchant.setStatus(MerchantStatusEnum.VALIDITY);
                lodMerchant.setExpirationTime(LocalDate.now().plusYears(buyLog.getServiceYear()));
            } else if (MerchantStatusEnum.VALIDITY.equals(lodMerchant.getStatus())) {
                // 未过期，所以过期时间是 过期时间 + 开通年限
                lodMerchant.setExpirationTime(lodMerchant.getExpirationTime().plusYears(buyLog.getServiceYear()));
            }

            MyTransactionTemplate.execute(transactionTemplate, accept -> {
                // 修改记录状态
                merchantBuyLogService.lambdaUpdate()
                        .set(MerchantBuyLog::getPayStatus, PayStatusEnum.YES_PAY)
                        .eq(MerchantBuyLog::getId, buyLog.getId())
                        .update();
                // 修改商户信息
                updateById(lodMerchant);
            }, "修改记录状态或更新商户信息出错！");

            return Boolean.TRUE;
        }

        // 获取用户信息并填充商户
        UserVO userVO = userFeignClient.getUserInfoById(buyLog.getUserId());
        Merchant merchant = new Merchant();
        merchant.setUserId(buyLog.getUserId());
        merchant.setMerchantName(userVO.getNickName());
        merchant.setPhone(userVO.getPhone());
        merchant.setExpirationTime(LocalDate.now().plusYears(buyLog.getServiceYear()));
        merchant.setStatus(MerchantStatusEnum.VALIDITY);
        merchant.setHeadViewUrl(userVO.getAvatarUrl());

        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            // 修改记录状态
            merchantBuyLogService.lambdaUpdate()
                    .set(MerchantBuyLog::getPayStatus, PayStatusEnum.YES_PAY)
                    .eq(MerchantBuyLog::getId, buyLog.getId())
                    .update();
            // 保存商户信息
            save(merchant);
        }, "修改记录状态或保存商户信息出错！");

        return Boolean.TRUE;
    }

    private OpenMerchantQrCodeVO updateQrCode(MerchantBuyLog merchantBuyLog) {
        // 重新生成二维码
        createQrCode(merchantBuyLog);

        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            // 更新数据
            merchantBuyLogService.updateById(merchantBuyLog);

            // 向 redis 中 set 支付宝公钥
            setRedisAlipayPublicKey(merchantBuyLog);
        }, "更新开通商户二维码或redis设置出错！");

        // 返回结果集
        return initOpenMerchantQrCode(merchantBuyLog);
    }

    private void createQrCode(MerchantBuyLog merchantBuyLog) {
        merchantBuyLog.setMoney(SbUtil.calculateBuyMerchantMoney(merchantBuyLog.getServiceYear(), parameterConfig.getExpense()));
        try {
            merchantBuyLog.setQrCode(
                    aliPay.getCode(myAliPayConfig.getAlipayClient(),
                            merchantBuyLog.getOrderNumber(),
                            parameterConfig.getOpenMerchantDescribe(),
                            merchantBuyLog.getMoney().toString(),
                            "",
                            merchantBuyLog.getCallbackUrl()
                    ));

            if (StringUtils.isBlank(merchantBuyLog.getQrCode())) {
                throw new SysException("获取支付二维码出错！");
            }
        } catch (AlipayApiException e) {
            log.error("获取支付二维码出错:", e);
            throw new SysException("获取支付二维码出错！");
        }
        merchantBuyLog.setQrCodeExpirationTime(SbUtil.getQrCodeExpirationTime(null));
    }

    /**
     * 向 redis 中 set 支付宝公钥
     *
     * @param merchantBuyLog
     */
    private void setRedisAlipayPublicKey(MerchantBuyLog merchantBuyLog) {
        Duration duration = Duration.between(LocalDateTime.now(), merchantBuyLog.getQrCodeExpirationTime());
        redisTemplate.opsForValue().set(
                SbUtil.alipayPublicKeyRedisKey(merchantBuyLog.getOrderNumber()),
                myAliPayConfig.getAlipayPublicKey(),
                duration.toMinutes(), TimeUnit.MINUTES);
    }

    private OpenMerchantQrCodeVO initOpenMerchantQrCode(MerchantBuyLog merchantBuyLog) {
        OpenMerchantQrCodeVO vo = new OpenMerchantQrCodeVO();

        vo.setMoney(merchantBuyLog.getMoney());
        vo.setQrCode(merchantBuyLog.getQrCode());
        vo.setOrderNumber(merchantBuyLog.getOrderNumber());
        vo.setName(parameterConfig.getOpenMerchantDescribe());
        return vo;
    }

    @Override
    public MerchantFeignInfoVO infoByUserId(Long userId) {
        return merchantConverter.converterToFeignVO(lambdaQuery().eq(Merchant::getUserId, userId)
                .one());
    }

    @Override
    public MerchantFeignInfoVO infoByMerchantId(Long merchantId) {
        return merchantConverter.converterToFeignVO(getById(merchantId));
    }

    @Override
    public void checkMerchantStatus() {
        LocalDate now = LocalDate.now();
        /**
         * 找到状态是未过期，且过期时间 小于 当前时间的商户
         * 这些就是要将状态改为已过期的数据
         */
        List<Merchant> list = lambdaQuery()
                .eq(Merchant::getStatus, MerchantStatusEnum.VALIDITY)
                .lt(Merchant::getExpirationTime, now)
                .list();

        List<Merchant> updateList = list.stream().map(item -> {
            Merchant merchant = new Merchant();
            merchant.setId(item.getId());
            merchant.setStatus(MerchantStatusEnum.INVALID);
            return merchant;
        }).collect(Collectors.toList());

        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            // 分割集合，每次批量更新 100 条数据
            CollUtil.split(updateList, 100).forEach(this::updateBatchById);
        }, "更新商户状态失败！");
    }

    @Override
    public MerchantVO infoById(Long id) {
        MerchantVO vo = merchantConverter.converter(getById(id));
        vo.setExist(Boolean.TRUE);
        vo.setExpirationTime(null);
        vo.setUserId(null);
        return vo;
    }
}