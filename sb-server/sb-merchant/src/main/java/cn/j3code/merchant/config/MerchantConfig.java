package cn.j3code.merchant.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @author J3
 * @package cn.j3code.merchant.config
 * @createTime 2023/7/6 - 10:26
 * @description
 */
@Configuration
@EnableFeignClients(basePackages = {"cn.j3code.merchant.client.feign"})
public class MerchantConfig {
}

