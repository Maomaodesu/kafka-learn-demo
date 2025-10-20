package cn.j3code.merchant.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

import java.util.List;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/7/13 - 16:14
 * @description
 */
@Data
public class HomeCommodityPageQuery extends QueryPage {

    /**
     * 商品名称
     */
    private String commodityName;

    /**
     * 商品类型
     */
    private String commodityType;

    /**
     * 商户名称
     */
    private String merchantName;

    private Long merchantId;

    /**
     * 是否收费
     */
    private Boolean charge;

    /**
     * id之前的数据
     */
    private Long beforeId;

    /**
     * 需要查询的数据id
     */
    private List<Long> dataIds;

    /**
     * 40 页所有id
     */
    private List<Long> idsBy40;
}
