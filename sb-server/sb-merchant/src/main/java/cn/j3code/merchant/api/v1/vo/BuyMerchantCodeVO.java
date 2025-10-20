package cn.j3code.merchant.api.v1.vo;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/7/3 - 22:52
 * @description
 */
@Accessors(chain = true)
@Data
public class BuyMerchantCodeVO {

    /**
     * 说明
     */
    private String explain;
    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 支付二维码
     */
    private String qrCode;

}
