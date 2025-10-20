package cn.j3code.common.pay.ali;

import cn.j3code.config.exception.SysException;
import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayConfig;
import com.alipay.api.DefaultAlipayClient;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Objects;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.common.pay.ali
 * @createTime 2023/7/3 - 22:58
 * @description 开通商户的支付配置类
 */
@Slf4j
@Data
@Configuration
@ConfigurationProperties(prefix = "ali.pay.config")
public class MyAliPayConfig {
    private volatile AlipayClient alipayClient;
    private String serverUrl;
    private String appId;
    private String privateKey;
    private String alipayPublicKey;
    private String payCallbackUrl;

    /**
     * 获取默认的阿里支付客户端
     *
     * @return
     */
    public AlipayClient getAlipayClient() {
        if (Objects.isNull(alipayClient)) {
            synchronized (this) {
                if (Objects.isNull(alipayClient)) {
                    AlipayConfig alipayConfig = new AlipayConfig();
                    alipayConfig.setServerUrl(Objects.requireNonNull(serverUrl, "支付宝网关不可为空！"));
                    alipayConfig.setAppId(Objects.requireNonNull(appId, "应用ID不可为空！"));
                    alipayConfig.setPrivateKey(Objects.requireNonNull(privateKey, "应用私钥不可为空！"));
                    alipayConfig.setAlipayPublicKey(Objects.requireNonNull(alipayPublicKey, "支付宝公钥不可为空！"));
                    alipayConfig.setFormat("JSON");
                    alipayConfig.setCharset("UTF-8");
                    alipayConfig.setSignType("RSA2");
                    try {
                        alipayClient = new DefaultAlipayClient(alipayConfig);
                    } catch (Exception e) {
                        // 错误处理
                        e.printStackTrace();
                    }
                }
            }
        }
        return alipayClient;
    }


    /**
     * 根据传入的参数，创建阿里支付客户端
     *
     * @param appId           应用id
     * @param privateKey      私钥
     * @param alipayPublicKey 阿里支付公钥
     * @return
     */
    public AlipayClient createAlipayClient(String appId, String privateKey, String alipayPublicKey) {
        AlipayConfig alipayConfig = new AlipayConfig();

        alipayConfig.setServerUrl(Objects.requireNonNull(serverUrl, "支付宝网关不可为空！"));
        alipayConfig.setAppId(Objects.requireNonNull(appId, "应用ID不可为空！"));
        alipayConfig.setPrivateKey(Objects.requireNonNull(privateKey, "应用私钥不可为空！"));
        alipayConfig.setAlipayPublicKey(Objects.requireNonNull(alipayPublicKey, "支付宝公钥不可为空！"));
        alipayConfig.setFormat("JSON");
        alipayConfig.setCharset("UTF-8");
        alipayConfig.setSignType("RSA2");
        try {
            return new DefaultAlipayClient(alipayConfig);
        } catch (Exception e) {
            // 错误处理
            log.error("创建阿里支付客户端失败:", e);
            throw new SysException("创建阿里支付客户端失败！");
        }
    }
}
