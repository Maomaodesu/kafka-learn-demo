package cn.j3code.config.vo.pay;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author J3
 * @package cn.j3code.config.vo.pay
 * @createTime 2023/7/21 - 9:51
 * @description
 */
@Data
public class PayBaseInfo {
    /**
     * 名称/描述
     */
    private String name;
    /**
     * 支付金额
     */
    private BigDecimal money;

    /**
     * 价格说明（优惠扣减说明等...）
     */
    private String moneyExplain;

    /**
     * 支付二维码
     */
    private String qrCode;
    /**
     * 订单编号
     */
    private String orderNumber;
}
