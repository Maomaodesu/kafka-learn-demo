package cn.j3code.merchant.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/9/12 - 23:07
 * @description
 */
@Data
public class CouponPageQuery extends QueryPage {

    private Long merchantId;

    /**
     * 商品id
     */
    @NotNull(message = "商品id不为空！")
    private Long commodityId;

    /**
     * 备注
     */
    private String remark;
}
