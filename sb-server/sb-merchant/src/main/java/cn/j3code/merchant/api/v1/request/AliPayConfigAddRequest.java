package cn.j3code.merchant.api.v1.request;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/7/18 - 9:47
 * @description
 */
@Data
public class AliPayConfigAddRequest {

    /**
     * id,传id为修改，不传为保存
     */
    private Long id;

    /**
     * 应用id
     */
    @NotBlank(message = "应用id不为空")
    private String appId;

    /**
     * 应用私钥
     */
    @NotBlank(message = "应用私钥不为空")
    private String privateKey;

    /**
     * 支付宝公钥
     */
    @NotBlank(message = "支付宝公钥不为空")
    private String alipayPublicKey;
}
