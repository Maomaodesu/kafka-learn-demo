package cn.j3code.config.vo.feign.coupon;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.config.vo.feign
 * @createTime 2023/9/12 - 16:51
 * @description
 */
@Data
public class CouponCreateRequest {

    /**
     * 用户id
     */
    @NotNull(message = "用户id不为空")
    private Long userId;
    /**
     * 商户头像
     */
    @NotBlank(message = "商户头像不为空")
    private String merchantAvatarUrl;
    /**
     * 商户名称
     */
    @NotBlank(message = "商户名称不为空")
    private String merchantName;
    /**
     * 商品名称
     */
    @NotBlank(message = "商品名称不为空")
    private String commodityName;
    /**
     * 优惠金额
     */
    @NotBlank(message = "优惠金额不为空")
    private String money;
    /**
     * 结束时间，格式
     * 2023/09/16 12:00
     */
    @NotBlank(message = "时间不为空")
    private String endTime;

    /**
     * 优惠券领取地址
     */
    @NotBlank(message = "优惠券领取地址不为空")
    private String acquireUrl;
}
