package cn.j3code.merchant.service;

import cn.j3code.merchant.api.v1.request.CouponAddRequest;
import cn.j3code.merchant.api.v1.request.CouponPageQuery;
import cn.j3code.merchant.api.v1.request.CouponUpdateRequest;
import cn.j3code.merchant.api.v1.vo.CouponInfoVO;
import cn.j3code.merchant.po.Coupon;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface CouponService extends IService<Coupon> {

    void create(CouponAddRequest request);

    String createImage(Long id);

    CouponInfoVO infoById(Long id);

    IPage<CouponInfoVO> couponPage(CouponPageQuery query);

    void update(CouponUpdateRequest request);

    void handlerCouponStatus();

    void stopCoupon(Long id, Boolean stop);
}
