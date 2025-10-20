package cn.j3code.config.util;

import org.jasypt.encryption.pbe.PooledPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.SimpleStringPBEConfig;

/**
 * @author J3（about：https://j3code.cn）
 * @package cn.j3code.config.util
 * @createTime 2022/11/26 - 16:38
 * @description
 */
public class JasyptUtil {

    /**
     * 加密解密使用的盐
     * 盐不要对外泄露，也即这个值在提交代码的时候请置空或更换其他值
     */
    private static String salt = "123";
    /**
     * 前后缀
     */
    private static String prefix = "ENC(";
    private static String suffix = ")";

    private static PooledPBEStringEncryptor encryptor;

    static {
        // 初始化加解密配置
        encryptor = new PooledPBEStringEncryptor();
        encryptor.setConfig(getConfig());
    }

    public static void main(String[] args) {
        // 需要加密的内容
        String str = "测试";
        // 加密
        String encrypt = encrypt(str);
        // 拼接前后缀，直接复制到配置文件即可
        System.out.println(prefix + encrypt + suffix);
        // 测试一下解密
        String decrypt = decrypt(encrypt);
        // 解密后的原文
        System.out.println(decrypt);
    }

    /**
     * 加密方法
     *
     * @param encrypt
     * @return
     */
    public static String encrypt(String encrypt) {
        return encryptor.encrypt(encrypt);
    }

    /**
     * 解密方法
     *
     * @param encrypt
     * @return
     */
    public static String decrypt(String encrypt) {
        return encryptor.decrypt(encrypt);
    }

    public static SimpleStringPBEConfig getConfig() {
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();
        // 加密解密使用的盐
        config.setPassword(salt);
        // 加密算法
        config.setAlgorithm("PBEWITHHMACSHA512ANDAES_256");
        config.setKeyObtentionIterations("1000");
        config.setPoolSize("1");
        config.setProviderName("SunJCE");
        config.setSaltGeneratorClassName("org.jasypt.salt.RandomSaltGenerator");
        config.setIvGeneratorClassName("org.jasypt.iv.RandomIvGenerator");
        config.setStringOutputType("base64");
        return config;
    }

}
