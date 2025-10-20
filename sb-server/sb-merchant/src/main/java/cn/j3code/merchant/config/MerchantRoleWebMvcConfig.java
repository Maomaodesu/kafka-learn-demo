package cn.j3code.merchant.config;

import cn.j3code.common.config.MyWebMvcConfig;
import cn.j3code.common.interceptor.IpBlackListInterceptor;
import cn.j3code.common.interceptor.SecurityInterceptor;
import cn.j3code.merchant.interceptor.MerchantRoleInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;

/**
 * @author J3
 * @package cn.j3code.bldbase.config
 * @createTime 2022/11/1 - 16:22
 * @description
 */
@Slf4j
@Configuration
public class MerchantRoleWebMvcConfig extends MyWebMvcConfig {

    private final MerchantRoleInterceptor merchantRoleInterceptor;

    public MerchantRoleWebMvcConfig(SecurityInterceptor securityInterceptor,
                                    IpBlackListInterceptor ipBlackListInterceptor,
                                    MerchantRoleInterceptor merchantRoleInterceptor) {
        super(securityInterceptor, ipBlackListInterceptor);
        this.merchantRoleInterceptor = merchantRoleInterceptor;
    }


    @Override
    public void addOtherInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(merchantRoleInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/**/merchant/info",
                        "/**/merchant/infoById",
                        "/**/merchant/openMerchantMoney",
                        "/**/merchant/getOpenMerchantQrCode",
                        "/**/merchant/verifyPay",
                        "/**/commodity/homeCommodityPage",
                        "/**/commodityType/commodityTypePage",
                        "/**/admin/**",
                        "/**/feign/**",
                        "/**/open-api/**/"
                );
    }
}
