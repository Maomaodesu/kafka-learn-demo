package cn.j3code.order.api.v1.vo;

import cn.j3code.order.po.CommodityOrder;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.order.api.v1.vo
 * @createTime 2023/8/3 - 10:00
 * @description 用户看到的订单对象
 */
@Data
public class UserOrderVO  extends CommodityOrder{
    /**
     * 商品名称
     */
    private String commodityName;
    /**
     * 商户名称
     */
    private String merchantName;
}
