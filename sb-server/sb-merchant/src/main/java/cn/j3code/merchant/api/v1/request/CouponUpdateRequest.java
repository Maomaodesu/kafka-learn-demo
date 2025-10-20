package cn.j3code.merchant.api.v1.request;

import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/9/12 - 16:17
 * @description
 */
@Data
public class CouponUpdateRequest {

    /**
     *
     */
    private Long id;

    /**
     * 备注
     */
    @NotBlank(message = "备注不为空")
    private String remark;

    /**
     * 优惠金额
     */
    @NotNull(message = "优惠金额不为空")
    @Min(value = 1)
    private BigDecimal money;

    /**
     * 数量
     */
    @NotNull(message = "优惠券数量不为空")
    @Min(value = 1)
    private Integer number;
}
