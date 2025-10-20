package cn.j3code.merchant.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/7/13 - 16:20
 * @description
 */
@Data
public class MerchantCommodityPageQuery extends QueryPage {

    /**
     * 商品名称
     */
    private String commodityName;

    /**
     * 商户id
     */
    private Long merchantId;

    /**
     * 是否收费
     */
    private Boolean charge;

    /**
     * 是否下架
     */
    private Boolean delist;

    /**
     * 是否删除
     */
    private Boolean delete;
}
