package cn.j3code.order.api.v1.vo;

import cn.j3code.order.po.CommodityOrder;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.order.api.v1.vo
 * @createTime 2023/8/3 - 9:59
 * @description
 */
@Data
public class MerchantOrderVO extends CommodityOrder {
    /**
     * 商品名称
     */
    private String commodityName;

    /**
     * 用户名称
     */
    private String userName;
}
