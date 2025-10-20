package cn.j3code.other.util;

import cn.j3code.common.config.TxCosConfig;
import com.qcloud.cos.COSClient;
import com.qcloud.cos.ClientConfig;
import com.qcloud.cos.auth.BasicCOSCredentials;
import com.qcloud.cos.auth.COSCredentials;

import java.util.Objects;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.other.util
 * @createTime 2023/7/16 - 12:24
 * @description
 */
public class COSClientUtil {


    /**
     * 统一 cos 上传客户端
     */
    private static COSClient cosClient;

    /**
     * 私有构造
     */
    private COSClientUtil() {
    }

    public static COSClient getCosClient(TxCosConfig txCosConfig) {
        if (Objects.isNull(cosClient)) {
            synchronized (COSClient.class) {
                if (Objects.isNull(cosClient)) {
                    // 1 初始化身份
                    COSCredentials cred = new BasicCOSCredentials(txCosConfig.getSecretId(), txCosConfig.getSecretKey());
                    // 2 创建配置，地域不设置，使用创建桶的默认地域
                    //ClientConfig clientConfig = new ClientConfig(new Region("ap-guangzhou"));
                    ClientConfig clientConfig = new ClientConfig();
                    // 3 生成 cos 客户端。
                    cosClient = new COSClient(cred, clientConfig);
                }
            }
        }
        return cosClient;
    }
}
