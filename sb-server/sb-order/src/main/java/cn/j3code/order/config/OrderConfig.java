package cn.j3code.order.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.order.config
 * @createTime 2023/7/22 - 16:44
 * @description
 */
@Configuration
@EnableFeignClients(basePackages = {"cn.j3code.order.client.feign"})
public class OrderConfig {
}
