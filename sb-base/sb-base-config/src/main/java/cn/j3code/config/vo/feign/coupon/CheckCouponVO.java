package cn.j3code.config.vo.feign.coupon;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author J3
 * @package cn.j3code.config.vo.feign.coupon
 * @createTime 2023/9/15 - 11:09
 * @description
 */
@Data
public class CheckCouponVO {

    private Boolean result;

    /**
     * 优惠金额
     */
    private BigDecimal money;

    /**
     * 优惠券id
     */
    private Long couponId;

    private String message;
}
