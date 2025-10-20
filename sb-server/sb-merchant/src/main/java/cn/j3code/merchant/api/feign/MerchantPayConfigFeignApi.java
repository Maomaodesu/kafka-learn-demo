package cn.j3code.merchant.api.feign;

import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.vo.feign.payconfig.AliPayConfigVO;
import cn.j3code.merchant.service.AliPayConfigService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.api.feign
 * @createTime 2023/7/22 - 16:28
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/merchantPayConfig")
@AllArgsConstructor
public class MerchantPayConfigFeignApi {

    private final AliPayConfigService aliPayConfigService;

    @GetMapping("/getAliPayConfigListByIds")
    public List<AliPayConfigVO> getAliPayConfigListByIds(@RequestParam("merchantIds") Long[] merchantIds){
        return aliPayConfigService.getAliPayConfigListByIds(merchantIds);
    }
}
