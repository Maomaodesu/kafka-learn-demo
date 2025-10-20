package cn.j3code.config.request;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.config.request
 * @createTime 2023/9/16 - 11:19
 * @description
 */
@Data
public class OrderPanelRequest {
    @NotNull(message = "商户id不为空")
    private Long merchantId;
    @NotNull(message = "开始时间不为空")
    private LocalDate startTime;
    @NotNull(message = "结束时间不为空")
    private LocalDate endTime;
}
