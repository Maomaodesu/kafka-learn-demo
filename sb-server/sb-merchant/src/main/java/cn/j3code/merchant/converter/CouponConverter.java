package cn.j3code.merchant.converter;

import cn.j3code.merchant.api.v1.request.CouponAddRequest;
import cn.j3code.merchant.api.v1.vo.CouponInfoVO;
import cn.j3code.merchant.api.v1.vo.CouponLogVO;
import cn.j3code.merchant.po.Coupon;
import cn.j3code.merchant.po.CouponLog;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/**
 * @author J3
 * @package cn.j3code.merchant.converter
 * @createTime 2023/9/12 - 16:26
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface CouponConverter {
    Coupon converter(CouponAddRequest request);

    CouponInfoVO converter(Coupon coupon);

    CouponLogVO converter(CouponLog couponLog);
}
