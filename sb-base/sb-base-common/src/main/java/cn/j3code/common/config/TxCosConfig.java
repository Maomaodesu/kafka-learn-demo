package cn.j3code.common.config;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package com.nchuatuo.scserver.config
 * @createTime 2023/5/27 - 10:27
 * @description
 */
@Slf4j
@Data
@Configuration
@ConfigurationProperties(prefix = "tx.cos")
public class TxCosConfig {
    /**
     * 访问域名
     */
    private String domain;

    /**
     * 桶名称
     */
    private String bucketName;

    /**
     * api密钥中的secretId
     */
    private String secretId;

    /**
     * api密钥中的应用密钥
     */
    private String secretKey;
}
