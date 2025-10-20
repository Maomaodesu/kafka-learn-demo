package cn.j3code.merchant.api.feign;

import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.vo.feign.merchant.MerchantFeignInfoVO;
import cn.j3code.merchant.service.MerchantService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @package cn.j3code.merchant.api.feign
 * @createTime 2023/8/3 - 10:41
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/merchant")
@AllArgsConstructor
public class MerchantFeignApi {

    private final MerchantService merchantService;

    /**
     * 获取商户信息，通过用户id
     * @param userId
     * @return
     */
    @GetMapping("/infoByUserId")
    public MerchantFeignInfoVO infoByUserId(@RequestParam("userId") Long userId){
        return merchantService.infoByUserId(userId);
    }

    /**
     * 获取商户信息，通过商户id
     * @param merchantId
     * @return
     */
    @GetMapping("/infoByMerchantId")
    public MerchantFeignInfoVO infoByMerchantId(@RequestParam("merchantId") Long merchantId){
        return merchantService.infoByMerchantId(merchantId);
    }
}
