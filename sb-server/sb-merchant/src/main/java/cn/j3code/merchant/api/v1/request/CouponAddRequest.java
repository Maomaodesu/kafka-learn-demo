package cn.j3code.merchant.api.v1.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/9/12 - 16:17
 * @description
 */
@Data
public class CouponAddRequest {

    /**
     * 创建不用传，修改要
     */
    private Long id;

    /**
     * 备注
     */
    @NotBlank(message = "备注不为空")
    private String remark;

    /**
     * 商品id
     */
    @NotNull(message = "商品id不为空")
    private Long commodityId;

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

    /**
     * 开始时间
     */
    @NotNull(message = "开始时间不为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @NotNull(message = "结束时间不为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime endTime;
}
