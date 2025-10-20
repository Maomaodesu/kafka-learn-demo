package cn.j3code.common.config;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package com.nchuatuo.scserver.config
 * @createTime 2023/5/27 - 10:27
 * @description
 */
@Slf4j
@Data
@Configuration
@ConfigurationProperties(prefix = "sb.parameter")
public class ParameterConfig {

    /**
     * feign 日志级别
     * //         NONE,
     * //         BASIC,
     * //         HEADERS,
     * //         FULL;
     */
    private String feignLogLevel = "FULL";


    /**
     * 小程序 appId
     */
    private String appid;

    /**
     * 小程序 appSecret
     */
    private String secret;

    private String userNamePrefix = "小老板";


    /**
     * 商户开通费用，默认 300，可配置
     */
    private Double expense = 0.1D;

    /**
     * 这个集合标识，商户开通的年限只能是这里面存在的数字
     */
    private Set<Integer> buyYearSet = Set.of(1, 2, 3);

    /**
     * 开通商户，订单的备注名称
     */
    private String openMerchantDescribe = "【小老板】开通商户";

    /**
     * 系统管理员账户信息
     */
    private AdminInfo adminInfo = new AdminInfo();

    @Data
    public static class AdminInfo{
        private String username = "admin";
        private String password = "123456";
    }
}
