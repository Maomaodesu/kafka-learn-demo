package cn.j3code.user.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @author J3
 * @package cn.j3code.user.config
 * @createTime 2023/8/3 - 10:54
 * @description
 */
@Configuration
@EnableFeignClients(basePackages = {"cn.j3code.user.client.feign"})
public class UserConfig {
}
