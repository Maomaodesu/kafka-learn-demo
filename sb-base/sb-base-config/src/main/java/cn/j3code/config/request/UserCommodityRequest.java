package cn.j3code.config.request;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.config.vo.feign.commodity
 * @createTime 2023/7/22 - 17:25
 * @description
 */
@Data
@Accessors(chain = true)
public class UserCommodityRequest {
    private Long userId;

    private Long commodityId;

    private Long merchantId;

    private BigDecimal money;
}
