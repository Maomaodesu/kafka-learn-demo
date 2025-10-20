package cn.j3code.common;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@Configuration
@ComponentScan(basePackages = {"cn.j3code"})
@EnableFeignClients(basePackages = {"cn.j3code.common.client.feign"})
public class AutoBaseCommon {
}
