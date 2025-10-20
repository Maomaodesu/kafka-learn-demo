package cn.j3code.merchant.service.impl;

import cn.hutool.core.util.RandomUtil;
import cn.j3code.common.lock.DistributedLockTemplate;
import cn.j3code.config.enums.CouponLogStatusEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.request.CheckCouponRequest;
import cn.j3code.config.request.UpdateOffsetCodeStatusRequest;
import cn.j3code.config.util.AssertUtil;
import cn.j3code.config.util.MyTransactionTemplate;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.vo.feign.coupon.CheckCouponVO;
import cn.j3code.config.vo.feign.user.UserVO;
import cn.j3code.merchant.api.v1.request.CouponLogPageQuery;
import cn.j3code.merchant.api.v1.request.MeCouponLogPageQuery;
import cn.j3code.merchant.api.v1.vo.CouponLogVO;
import cn.j3code.merchant.client.feign.UserFeignClient;
import cn.j3code.merchant.converter.CouponConverter;
import cn.j3code.merchant.enums.CouponStatusEnum;
import cn.j3code.merchant.mapper.CouponLogMapper;
import cn.j3code.merchant.po.Coupon;
import cn.j3code.merchant.po.CouponLog;
import cn.j3code.merchant.service.CouponLogService;
import cn.j3code.merchant.service.CouponService;
import cn.j3code.merchant.util.MerchantSecurityUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class CouponLogServiceImpl extends ServiceImpl<CouponLogMapper, CouponLog>
        implements CouponLogService {

    private final CouponConverter couponConverter;
    private final UserFeignClient userFeignClient;
    private final CouponService couponService;
    private final DistributedLockTemplate distributedLockTemplate;
    private final TransactionTemplate transactionTemplate;

    @Override
    public IPage<CouponLogVO> page(CouponLogPageQuery query) {
        Coupon coupon = couponService.lambdaQuery()
                .eq(Coupon::getId, Long.parseLong(query.getCouponId()))
                .eq(Coupon::getMerchantId, MerchantSecurityUtil.getMerchantId())
                .one();
        AssertUtil.isTrue((Objects.isNull(coupon)), "优惠券不存在！");

        // 排序分页查询
        Page<CouponLog> pageOrder = new Page<>(query.getCurrent(), query.getSize());
        pageOrder.addOrder(new OrderItem(SbUtil.xXTox_x(query.getColumn()), query.isAsc()));

        Page<CouponLog> page = lambdaQuery()
                .eq(Objects.nonNull(query.getLogStatus()), CouponLog::getLogStatus, query.getLogStatus())
                .eq(CouponLog::getMerchantId, MerchantSecurityUtil.getMerchantId())
                .eq(CouponLog::getCouponId, coupon.getId())
                .page(pageOrder);
        IPage<CouponLogVO> voiPage = page.convert(couponConverter::converter);
        if (CollectionUtils.isEmpty(voiPage.getRecords())) {
            return voiPage;
        }

        // 填充用户信息
        Map<Long, UserVO> userVOMap = userFeignClient.getUserInfoByIds(voiPage.getRecords().stream().map(CouponLog::getUserId).toArray(Long[]::new))
                .stream().collect(Collectors.toMap(UserVO::getId, item -> item));
        for (CouponLogVO couponLogVO : voiPage.getRecords()) {
            if (Objects.isNull(userVOMap.get(couponLogVO.getUserId()))) {
                continue;
            }
            couponLogVO.setNickName(userVOMap.get(couponLogVO.getUserId()).getNickName());
            couponLogVO.setAvatarUrl(userVOMap.get(couponLogVO.getUserId()).getAvatarUrl());
            couponLogVO.setRemark(coupon.getRemark());
        }
        return voiPage;
    }

    @Override
    public void create(Long couponId) {
        Coupon coupon = couponService.getById(couponId);
        AssertUtil.isTrue((Objects.isNull(coupon)), "优惠券不存在！");

        if (Boolean.FALSE.equals(coupon.getEffective())) {
            throw new SysException("优惠券已停用！");
        }

        if (CouponStatusEnum.LOCK.equals(coupon.getCouponStatus())) {
            throw new SysException("优惠券锁定中，不可领取！");
        }

        if (!CouponStatusEnum.START.equals(coupon.getCouponStatus())) {
            throw new SysException("请在规定时间内领取！");
        }

        if (coupon.getNumber() <= 0) {
            throw new SysException("很遗憾，优惠券已领完！");
        }

        if (lambdaQuery()
                .eq(CouponLog::getUserId, SecurityUtil.getUserId())
                .eq(CouponLog::getCouponId, couponId)
                .count() > 0) {
            throw new SysException("不可重复领取！");
        }

        /**
         * 扣减优惠券库存部分可优化
         * 1、目前是 CAS + 循环，直接扣减 MySQL 实现（待优化）
         * 2、暂定...
         */
        distributedLockTemplate.execute(String.format("%s-%s", couponId, SecurityUtil.getUserId()), () -> {
            if (lambdaQuery()
                    .eq(CouponLog::getUserId, SecurityUtil.getUserId())
                    .eq(CouponLog::getCouponId, couponId)
                    .count() > 0) {
                throw new SysException("不可重复领取！");
            }

            // 开启事务
            MyTransactionTemplate.execute(transactionTemplate, accept -> {
                boolean update = couponService.lambdaUpdate()
                        .set(Coupon::getNumber, coupon.getNumber() - 1)
                        .eq(Coupon::getId, couponId)
                        .eq(Coupon::getNumber, coupon.getNumber())
                        .gt(Coupon::getNumber, 0)
                        .update();
                // CAS + 循环，修改 优惠券 数量
                Coupon newCoupon = null;
                while (Boolean.FALSE.equals(update)) {
                    newCoupon = couponService.getById(couponId);
                    if (newCoupon.getNumber() <= 0) {
                        throw new SysException("很遗憾，优惠券已领完！");
                    }
                    update = couponService.lambdaUpdate()
                            .set(Coupon::getNumber, newCoupon.getNumber() - 1)
                            .eq(Coupon::getId, couponId)
                            .eq(Coupon::getNumber, newCoupon.getNumber())
                            .gt(Coupon::getNumber, 0)
                            .update();
                }

                // 保存用户领取记录
                CouponLog couponLog = new CouponLog();
                couponLog.setLogStatus(CouponLogStatusEnum.NOT_USE);
                couponLog.setCouponId(coupon.getId());
                couponLog.setMerchantId(coupon.getMerchantId());
                couponLog.setUserId(SecurityUtil.getUserId());
                couponLog.setOffsetCode(offsetCodeCreate(coupon.getId()));
                save(couponLog);
            }, "很遗憾，优惠券已领完！");
        });
    }

    /**
     * 抵扣码生成
     *
     * @param couponId
     * @return
     */
    private String offsetCodeCreate(Long couponId) {
        String s_1 = RandomUtil.randomString(8).toUpperCase();
        String s_2 = RandomUtil.randomString(couponId.toString(), 2);
        String s_3 = RandomUtil.randomString(couponId.toString(), 2);
        return s_2 + s_1 + s_3;
    }

    @Override
    public IPage<CouponLogVO> mePage(MeCouponLogPageQuery query) {

        return getBaseMapper().mePage(new Page<>(query.getCurrent(), query.getSize()), query);
    }

    @Override
    public CheckCouponVO checkCouponOffsetCode(CheckCouponRequest request) {
        CouponLog couponLog = lambdaQuery()
                .eq(CouponLog::getUserId, request.getUserId())
                .eq(CouponLog::getOffsetCode, request.getOffsetCode())
                .one();

        if (Objects.isNull(couponLog)) {
            return errorInfo("抵扣码不存在！");
        }

        if (CouponLogStatusEnum.END_USE.equals(couponLog.getLogStatus())) {
            return errorInfo("抵扣码已被使用！");
        }

        if (CouponLogStatusEnum.IN_USE.equals(couponLog.getLogStatus())) {

            if (Objects.isNull(request.getOrderNumber())) {
                return errorInfo("抵扣码被其它订单占用，不可使用！");
            }

            if (Objects.nonNull(request.getOrderNumber()) && !request.getOrderNumber().equals(couponLog.getOrderNumber())) {
                return errorInfo("抵扣码被其它订单占用，不可使用！");
            }
        }

        // 获取优惠券信息，对优惠券进行检查
        Coupon coupon = couponService.getById(couponLog.getCouponId());
        if (Objects.isNull(coupon)) {
            return errorInfo("优惠券数据不存在，抵扣码失效！");
        }

        if (Boolean.FALSE.equals(coupon.getEffective())) {
            return errorInfo("商家停用优惠券，抵扣码失效！");
        }

        if (!coupon.getCommodityId().equals(request.getCommodityId())) {
            return errorInfo("该商品不存在此抵扣码！");
        }

        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(coupon.getStartTime())) {
            return errorInfo("优惠券还没开始，不可使用抵扣码！");
        }

        if (now.isAfter(coupon.getEndTime())) {
            return errorInfo("优惠券已结束，不可使用抵扣码！");
        }

        CheckCouponVO checkCouponVO = new CheckCouponVO();
        checkCouponVO.setResult(Boolean.TRUE);
        checkCouponVO.setMoney(coupon.getMoney());
        checkCouponVO.setCouponId(coupon.getId());
        return checkCouponVO;
    }

    @Override
    public void updateOffsetCodeStatus(UpdateOffsetCodeStatusRequest request) {
        if (StringUtils.isBlank(request.getOffsetCode())) {
            /**
             * 支付成功之后,会走这里
             * 因为回调是通过订单号
             */
            lambdaUpdate()
                    .set(CouponLog::getLogStatus, request.getCouponLogStatus())
                    .eq(CouponLog::getOrderNumber, request.getOrderNumber())
                    .update();
            return;
        }
        /**
         * 第一次生成订单的时候会走这里
         * 修改抵扣码状态,并关联订单号
         */
        lambdaUpdate()
                .set(CouponLog::getOrderNumber, request.getOrderNumber())
                .set(CouponLog::getLogStatus, request.getCouponLogStatus())
                .eq(CouponLog::getCouponId, request.getCouponId())
                .eq(CouponLog::getOffsetCode, request.getOffsetCode())
                .update();
    }

    private CheckCouponVO errorInfo(String error) {
        CheckCouponVO checkCouponVO = new CheckCouponVO();
        checkCouponVO.setResult(Boolean.FALSE);
        checkCouponVO.setMessage(error);
        return checkCouponVO;
    }
}




