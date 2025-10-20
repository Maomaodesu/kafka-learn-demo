package cn.j3code.user.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.vo.feign.community.FollowVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author J3
 * @package cn.j3code.user.client.feign
 * @createTime 2023/9/4 - 11:08
 * @description
 */
@FeignClient(value = ServerNameConstants.COMMUNITY, path = "/feign/follow", contextId = "FollowFeignClient")
public interface FollowFeignClient {

    /**
     * 获取 id 用户的 关注信息
     * @param id 被获取信息的用户id
     * @param userId 当前登录人id
     * @return
     */
    @GetMapping("/userFollowInfo")
    FollowVO userFollowInfo(@RequestParam("id") Long id, @RequestParam("userId") Long userId);
}
