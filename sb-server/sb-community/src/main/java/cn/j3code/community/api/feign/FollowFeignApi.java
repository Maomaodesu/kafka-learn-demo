package cn.j3code.community.api.feign;

import cn.j3code.community.service.UserFollowService;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.vo.feign.community.FollowVO;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @package cn.j3code.community.api.feign
 * @createTime 2023/9/4 - 10:22
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/follow")
@AllArgsConstructor
public class FollowFeignApi {

    private final UserFollowService userFollowService;

    /**
     * 获取 id 用户的 关注信息
     * @param id 被获取信息的用户id
     * @param userId 当前登录人id
     * @return
     */
    @GetMapping("/userFollowInfo")
    public FollowVO userFollowInfo(@RequestParam("id") Long id, @RequestParam("userId") Long userId) {
        return userFollowService.userFollowInfo(id, userId);
    }
}
