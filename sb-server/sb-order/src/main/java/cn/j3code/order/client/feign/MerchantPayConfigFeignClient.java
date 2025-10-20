package cn.j3code.order.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.vo.feign.payconfig.AliPayConfigVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.order.client.feign
 * @createTime 2023/7/22 - 16:41
 * @description
 */
@FeignClient(value = ServerNameConstants.MERCHANT, path = "/feign/merchantPayConfig", contextId="MerchantPayConfigFeignClient")
public interface MerchantPayConfigFeignClient {

    /**
     * 根据商户id 获取 商户支付配置
     *
     * @param merchantIds
     * @return
     */
    @GetMapping("/getAliPayConfigListByIds")
    List<AliPayConfigVO> getAliPayConfigListByIds(@RequestParam("merchantIds") Long[] merchantIds);
}
