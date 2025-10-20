package cn.j3code.config.vo.feign.payconfig;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.config.vo.feign.payconfig
 * @createTime 2023/7/22 - 16:37
 * @description
 */
@Data
@Accessors(chain = true)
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

    /**
     *
     */
    private LocalDateTime createTime;

    /**
     *
     */
    private LocalDateTime updateTime;
}
