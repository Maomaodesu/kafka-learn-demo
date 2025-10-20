package cn.j3code.merchant.api.v1.vo;

import cn.j3code.merchant.po.AliPayConfig;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/7/18 - 9:59
 * @description
 */
@Data
public class AliPayConfigVO {
    private Long id;

    /**
     * 商户id
     */
    private Long merchantId;

    /**
     * 应用id
     */
    private String appId;

    /**
     * 应用私钥
     */
    private String privateKey;

    /**
     * 支付宝公钥
     */
    private String alipayPublicKey;
}
