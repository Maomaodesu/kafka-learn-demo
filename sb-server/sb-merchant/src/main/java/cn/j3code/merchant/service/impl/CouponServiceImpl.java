package cn.j3code.merchant.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.j3code.config.constant.CallbackUrlConstants;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.util.AssertUtil;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.vo.feign.coupon.CouponCreateRequest;
import cn.j3code.merchant.api.v1.request.CouponAddRequest;
import cn.j3code.merchant.api.v1.request.CouponPageQuery;
import cn.j3code.merchant.api.v1.request.CouponUpdateRequest;
import cn.j3code.merchant.api.v1.vo.CouponInfoVO;
import cn.j3code.merchant.client.feign.CouponImageFeignClient;
import cn.j3code.merchant.converter.CouponConverter;
import cn.j3code.merchant.enums.CouponStatusEnum;
import cn.j3code.merchant.mapper.CouponMapper;
import cn.j3code.merchant.po.Coupon;
import cn.j3code.merchant.service.CouponService;
import cn.j3code.merchant.util.MerchantSecurityUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class CouponServiceImpl extends ServiceImpl<CouponMapper, Coupon> implements CouponService {

    private final CouponConverter couponConverter;
    private final CouponImageFeignClient couponImageFeignClient;

    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public void create(CouponAddRequest request) {
        Coupon coupon = couponConverter.converter(request);
        coupon.setMerchantId(MerchantSecurityUtil.getMerchantId());
        // 计算优惠券状态
        coupon.setCouponStatus(handlerCouponStatus(coupon));

        save(coupon);
    }

    private CouponStatusEnum handlerCouponStatus(Coupon coupon) {
        LocalDateTime now = LocalDateTime.now();

        LocalDateTime startTime_1 = coupon.getStartTime().plusMinutes(-5);
        LocalDateTime startTime_2 = coupon.getStartTime().plusMinutes(5);

        LocalDateTime endTime_1 = coupon.getEndTime().plusMinutes(-5);
        LocalDateTime endTime_2 = coupon.getEndTime().plusMinutes(5);

        if (now.isBefore(startTime_1)) {
            return CouponStatusEnum.NOT_START;
        }

        if (now.isBefore(startTime_2)) {
            return CouponStatusEnum.LOCK;
        }

        if (now.isBefore(endTime_1)) {
            return CouponStatusEnum.START;
        }

        if (now.isBefore(endTime_2)) {
            return CouponStatusEnum.LOCK;
        }

        return CouponStatusEnum.END;
    }

    @Override
    public String createImage(Long id) {
        Coupon coupon = lambdaQuery()
                .eq(Coupon::getMerchantId, MerchantSecurityUtil.getMerchantId())
                .eq(Coupon::getId, id)
                .one();
        AssertUtil.isTrue(Objects.isNull(coupon), "优惠券数据不存在！");
        if (StringUtils.isNotBlank(coupon.getShareImageUrl())) {
            // 存在优惠券分享链接，直接返回
            return coupon.getShareImageUrl();
        }
        CouponCreateRequest request = getBaseMapper().getCouponCreateInfoById(id);
        // 限制优惠价格为整数
        request.setMoney(coupon.getMoney().toString().replace(".00", ""));
        request.setUserId(SecurityUtil.getUserId());
        DateTimeFormatter dfDateTime = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
        request.setEndTime(dfDateTime.format(coupon.getEndTime()));
        request.setAcquireUrl(CallbackUrlConstants.COUPON_GET_URL + id);

        String imgUrl = couponImageFeignClient.create(request);
        if (StringUtils.isBlank(imgUrl)) {
            throw new SysException("生成图片出错！");
        }
        lambdaUpdate().set(Coupon::getShareImageUrl, imgUrl).eq(Coupon::getId, id).update();
        return imgUrl;
    }

    @Override
    public CouponInfoVO infoById(Long id) {
        /**
         * 先走 redis ，不存在再走 MySQL
         */
        Object obj = redisTemplate.opsForValue().get(SbUtil.couponInfoKey(id));
        if (Objects.nonNull(obj)) {
            return JSON.parseObject(obj.toString(), CouponInfoVO.class);
        }

        Coupon coupon = getById(id);
        AssertUtil.isTrue(Objects.isNull(coupon), "优惠券不存在！");
        CouponInfoVO infoVO = couponConverter.converter(coupon);
        CouponCreateRequest request = getBaseMapper().getCouponCreateInfoById(id);
        infoVO.setMerchantName(request.getMerchantName());
        infoVO.setMerchantAvatarUrl(request.getMerchantAvatarUrl());
        infoVO.setCommodityName(request.getCommodityName());

        redisTemplate.opsForValue().set(SbUtil.couponInfoKey(id), JSON.toJSONString(infoVO));
        return infoVO;
    }

    @Override
    public IPage<CouponInfoVO> couponPage(CouponPageQuery query) {
        // 排序手段
        Page<Coupon> pageOrder = new Page<>(query.getCurrent(), query.getSize());
        pageOrder.addOrder(new OrderItem(SbUtil.xXTox_x(query.getColumn()), query.isAsc()));

        Page<Coupon> page = lambdaQuery()
                .eq(Coupon::getMerchantId, query.getMerchantId())
                .eq(Coupon::getCommodityId, query.getCommodityId())
                .like(StringUtils.isNotBlank(query.getRemark()), Coupon::getRemark, query.getRemark())
                .page(pageOrder);
        IPage<CouponInfoVO> infoVOIPage = page.convert(couponConverter::converter);

        infoVOIPage.getRecords().forEach(couponVO -> {
            couponVO.setGetCouponUrl(CallbackUrlConstants.COUPON_GET_URL + couponVO.getId());
        });
        return infoVOIPage;
    }

    @Override
    public void update(CouponUpdateRequest request) {
        Coupon coupon = lambdaQuery()
                .eq(Coupon::getMerchantId, MerchantSecurityUtil.getMerchantId())
                .eq(Coupon::getId, request.getId())
                .one();
        AssertUtil.isTrue(Objects.isNull(coupon), "优惠券不存在！");

        if (CouponStatusEnum.END.equals(coupon.getCouponStatus())) {
            throw new SysException("优惠券已结束，不可修改！");
        }

        if (CouponStatusEnum.LOCK.equals(coupon.getCouponStatus())) {
            throw new SysException("优惠券锁定中，不可修改！");
        }

        /**
         * 每次修改优惠券信息，都删除推广 url，使其重新生成推广图片 并且 移除缓存信息
         */
        boolean update = lambdaUpdate()
                .set(Coupon::getShareImageUrl, "")
                .set(Coupon::getRemark, request.getRemark())
                .set(Coupon::getMoney, request.getMoney())
                .set(Coupon::getNumber, request.getNumber())
                .eq(Coupon::getId, coupon.getId())
                .eq(Coupon::getNumber, coupon.getNumber())
                .update();

        // CAS + 循环，修改数据，防止出现数据问题
        while (Boolean.FALSE.equals(update)) {
            coupon = getById(coupon.getId());
            update = lambdaUpdate()
                    .set(Coupon::getShareImageUrl, "")
                    .set(Coupon::getRemark, request.getRemark())
                    .set(Coupon::getMoney, request.getMoney())
                    .set(Coupon::getNumber, request.getNumber())
                    .eq(Coupon::getId, coupon.getId())
                    .eq(Coupon::getNumber, coupon.getNumber())
                    .update();
        }

        redisTemplate.delete(SbUtil.couponInfoKey(coupon.getId()));
    }

    @Override
    public void handlerCouponStatus() {
        // 找到所有非过期优惠券
        List<Coupon> couponList = lambdaQuery()
                .ne(Coupon::getCouponStatus, CouponStatusEnum.END)
                .list();
        if (CollectionUtils.isEmpty(couponList)) {
            return;
        }

        CollUtil.split(couponList, 500).forEach(list -> {
            List<Coupon> updateList = new ArrayList<>();
            for (Coupon coupon : list) {
                CouponStatusEnum statusEnum = handlerCouponStatus(coupon);
                if (coupon.getCouponStatus().equals(statusEnum)) {
                    continue;
                }
                Coupon updateCoupon = new Coupon();
                updateCoupon.setId(coupon.getId());
                updateCoupon.setCouponStatus(statusEnum);
                updateList.add(updateCoupon);
            }
            if (CollectionUtils.isNotEmpty(updateList)) {
                updateBatchById(updateList);
            }
        });
    }

    @Override
    public void stopCoupon(Long id, Boolean stop) {
        boolean update = lambdaUpdate()
                .set(Coupon::getEffective, stop)
                .eq(Coupon::getMerchantId, MerchantSecurityUtil.getMerchantId())
                .eq(Coupon::getId, id)
                .update();

        if (Boolean.FALSE.equals(update)) {
            throw new SysException("数据不存在，修改失败！");
        }
    }
}




