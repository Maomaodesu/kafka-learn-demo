package cn.j3code.merchant.service;

import cn.j3code.config.request.CheckCouponRequest;
import cn.j3code.config.request.UpdateOffsetCodeStatusRequest;
import cn.j3code.config.vo.feign.coupon.CheckCouponVO;
import cn.j3code.merchant.api.v1.request.CouponLogPageQuery;
import cn.j3code.merchant.api.v1.request.MeCouponLogPageQuery;
import cn.j3code.merchant.api.v1.vo.CouponLogVO;
import cn.j3code.merchant.po.CouponLog;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.validation.annotation.Validated;

/**
 *
 */
public interface CouponLogService extends IService<CouponLog> {
    IPage<CouponLogVO> page(@Validated CouponLogPageQuery query);

    void create(Long couponId);

    IPage<CouponLogVO> mePage(MeCouponLogPageQuery query);

    CheckCouponVO checkCouponOffsetCode(CheckCouponRequest request);

    void updateOffsetCodeStatus(UpdateOffsetCodeStatusRequest request);

}
