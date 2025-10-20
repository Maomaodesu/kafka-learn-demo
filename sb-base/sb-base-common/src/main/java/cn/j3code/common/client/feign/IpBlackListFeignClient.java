package cn.j3code.common.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.constant.UrlPrefixConstants;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author J3
 * @package cn.j3code.common.client.feign
 * @createTime 2023/7/11 - 14:09
 * @description
 */
@FeignClient(value = ServerNameConstants.OTHER, path = UrlPrefixConstants.FEIGN + "/ipBlackList")
public interface IpBlackListFeignClient {

    /**
     * 记录请求ip
     *
     * @param ip
     */
    @GetMapping("/recordIp")
    void recordIp(@RequestParam("ip") String ip);
}
