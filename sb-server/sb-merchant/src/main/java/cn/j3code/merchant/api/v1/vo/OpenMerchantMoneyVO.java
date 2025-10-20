package cn.j3code.merchant.api.v1.vo;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/7/3 - 21:56
 * @description
 */
@Accessors(chain = true)
@Data
public class OpenMerchantMoneyVO {

    /**
     * 开通年限
     */
    private Integer year;

    /**
     * 优惠后的金额
     */
    private BigDecimal newMoney;

    /**
     * 原价
     */
    private BigDecimal lodMoney;

}
