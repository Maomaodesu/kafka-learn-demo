package cn.j3code.config.request;

import cn.j3code.config.enums.CouponLogStatusEnum;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.config.request
 * @createTime 2023/9/15 - 14:54
 * @description
 */
@Data
public class UpdateOffsetCodeStatusRequest {
    /**
     * (使用抵消码)
     * 条件组一
     */
    private String offsetCode;
    private Long couponId;

    /**
     * (支付成功,更该抵消码状态)
     * 条件组二
     */
    private String orderNumber;

    @NotNull(message = "状态不为空")
    private CouponLogStatusEnum couponLogStatus;
}
