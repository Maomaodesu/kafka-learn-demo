package cn.j3code.common.config;

import cn.j3code.common.interceptor.IpBlackListInterceptor;
import cn.j3code.common.interceptor.SecurityInterceptor;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author J3
 * @package cn.j3code.bldbase.config
 * @createTime 2022/11/1 - 16:22
 * @description
 */
@Slf4j
@Configuration
@AllArgsConstructor
public class MyWebMvcConfig implements WebMvcConfigurer {

    private final SecurityInterceptor securityInterceptor;
    private final IpBlackListInterceptor ipBlackListInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 安全拦截器其实就是记录用户的信息和请求ip，所以每个请求都进行拦截记录
        registry.addInterceptor(securityInterceptor)
                .addPathPatterns("/**");

        // 添加记录 ip 的拦截器，排除记录 ip 方法本身
        registry.addInterceptor(ipBlackListInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/**/feign/**",
                        "/**/open-api/**/",
                        "/**/homeCommodityInfo",
                        "/**/homeCommodityPage",
                        "/**/commodityType/commodityTypePage",
                        "/**/recordIp"
                );
        // 钩子方法，子类实现
        addOtherInterceptors(registry);
    }

    /**
     * 子类实现，添加其它拦截器
     *
     * @param registry
     */
    public void addOtherInterceptors(InterceptorRegistry registry) {

    }
}
