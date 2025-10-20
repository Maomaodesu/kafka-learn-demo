package cn.j3code.config.vo.feign.order;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.config.vo.feign.order
 * @createTime 2023/9/16 - 11:16
 * @description
 */
@Data
public class OrderPanelVO {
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
