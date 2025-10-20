package cn.j3code.config.request;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.config.request
 * @createTime 2023/9/15 - 10:48
 * @description
 */
@Data
public class CheckCouponRequest {
    @NotNull(message = "商品id不为空")
    private Long commodityId;
    @NotNull(message = "抵消码不为空")
    private String offsetCode;
    @NotNull(message = "userId不为空")
    private Long userId;
    /**
     * 订单编号
     */
    private String orderNumber;
}
