package cn.j3code.merchant.api.v1.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/9/16 - 10:57
 * @description
 */
@Data
public class PanelVO {

    /**
     * 在售商品数量
     */
    private Integer forSaleCommodityNumber;

    /**
     * 商品总查看数
     */
    private Integer commodityLookNumber;

    /**
     * 订单数
     */
    private Integer orderNumber;

    /**
     * 支付成功订单数
     */
    private Integer payYesOrderNumber;

    /**
     * 总金额
     */
    private BigDecimal totalMoney;
}
