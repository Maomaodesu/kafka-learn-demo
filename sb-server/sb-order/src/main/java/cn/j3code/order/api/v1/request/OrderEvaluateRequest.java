package cn.j3code.order.api.v1.request;

import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.order.api.v1.request
 * @createTime 2023/8/7 - 18:12
 * @description
 */
@Data
public class OrderEvaluateRequest {

    @NotBlank(message = "内容不为空")
    @Length(max = 800)
    private String content;

    @NotNull(message = "订单id不为空")
    private Long orderId;
}
