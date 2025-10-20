package cn.j3code.merchant.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/9/14 - 17:37
 * @description
 */
@Data
public class MeCouponLogPageQuery extends QueryPage {

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 商品名称
     */
    private String commodityName;
}
