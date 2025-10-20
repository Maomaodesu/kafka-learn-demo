package cn.j3code.order.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.vo.feign.merchant.MerchantFeignInfoVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author J3
 * @package cn.j3code.user.client.feign
 * @createTime 2023/8/3 - 10:52
 * @description
 */
@FeignClient(value = ServerNameConstants.MERCHANT, path = "/feign/merchant", contextId = "MerchantFeignClient")
public interface MerchantFeignClient {
    /**
     * 获取商户信息，通过用户id
     *
     * @param userId
     * @return
     */
    @GetMapping("/infoByUserId")
    MerchantFeignInfoVO infoByUserId(@RequestParam("userId") Long userId);

    /**
     * 获取商户信息，通过商户id
     *
     * @param merchantId
     * @return
     */
    @GetMapping("/infoByMerchantId")
    MerchantFeignInfoVO infoByMerchantId(@RequestParam("merchantId") Long merchantId);
}
