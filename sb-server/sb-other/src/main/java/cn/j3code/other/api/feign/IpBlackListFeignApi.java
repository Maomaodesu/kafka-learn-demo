package cn.j3code.other.api.feign;

import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.other.service.IpBlackListService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @package cn.j3code.other.api.feign
 * @createTime 2023/7/11 - 14:03
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/ipBlackList")
@AllArgsConstructor
public class IpBlackListFeignApi {
    private final IpBlackListService ipBlackListService;

    /**
     * 记录传进来的请求 ip
     *
     * @param ip
     */
    @GetMapping("/recordIp")
    public void recordIp(@RequestParam("ip") String ip) {
        ipBlackListService.recordIp(ip);
    }
}
