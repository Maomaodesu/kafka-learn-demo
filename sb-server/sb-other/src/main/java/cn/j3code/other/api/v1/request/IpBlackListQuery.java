package cn.j3code.other.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * @author J3
 * @package cn.j3code.other.api.v1.request
 * @createTime 2023/7/11 - 17:00
 * @description
 */
@Data
public class IpBlackListQuery extends QueryPage {
    private String ip;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
}
