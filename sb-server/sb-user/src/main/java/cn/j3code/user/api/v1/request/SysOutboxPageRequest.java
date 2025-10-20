package cn.j3code.user.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * @author J3
 * @package cn.j3code.user.api.v1.request
 * @createTime 2023/8/25 - 15:10
 * @description
 */
@Data
public class SysOutboxPageRequest extends QueryPage {

    /**
     * 开始时间（年月日）
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTime;
    /**
     * 结束时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;
}
