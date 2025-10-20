package cn.j3code.merchant.mapper;

import cn.j3code.config.vo.feign.coupon.CouponCreateRequest;
import cn.j3code.merchant.po.Coupon;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Entity cn.j3code.merchant.po.Coupon
 */
public interface CouponMapper extends BaseMapper<Coupon> {

    CouponCreateRequest getCouponCreateInfoById(@Param("id") Long id);
}




