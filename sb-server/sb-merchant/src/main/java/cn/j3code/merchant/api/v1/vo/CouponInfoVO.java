package cn.j3code.merchant.api.v1.vo;

import cn.j3code.merchant.po.Coupon;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/9/12 - 18:27
 * @description
 */
@Data
public class CouponInfoVO extends Coupon {
    /**
     * 商户头像
     */
    private String merchantAvatarUrl;
    /**
     * 商户名称
     */
    private String merchantName;
    /**
     * 商品名称
     */
    private String commodityName;

    /**
     * 获取优惠券链接
     */
    private String getCouponUrl;
}
