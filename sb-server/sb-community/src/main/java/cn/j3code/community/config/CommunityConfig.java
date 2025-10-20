package cn.j3code.community.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.config
 * @createTime 2023/8/7 - 22:05
 * @description
 */
@Configuration
@EnableFeignClients(basePackages = {"cn.j3code.community.client.feign"})
public class CommunityConfig {
}
