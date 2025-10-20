package cn.j3code.community.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.community.api.v1.request.FollowUserInfoPageRequest;
import cn.j3code.community.api.v1.vo.FollowUserInfoVO;
import cn.j3code.community.service.UserFollowService;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.enums.FollowStatusEnum;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @folder 用户端/用户关注相关接口
 * @package cn.j3code.community.api.v1.controller
 * @createTime 2023/9/3 - 11:35
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/userFollow")
public class UserFollowController {

    private final UserFollowService userFollowService;

    /**
     * 关注
     *
     * @param userId 用户id
     * @param status 状态
     */
    @GetMapping("/follow")
    public void follow(@RequestParam("userId") Long userId, @RequestParam("status") FollowStatusEnum status) {
        userFollowService.follow(userId, status);
    }

    /**
     * 查询用户的关注列表
     *
     * @param request
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<FollowUserInfoVO>}
     * @return
     */
    @GetMapping("/followUserPage")
    public IPage<FollowUserInfoVO> followUserPage(@Validated FollowUserInfoPageRequest request) {
        return userFollowService.followUserPage(request);
    }

    /**
     * 查询用户的粉丝列表
     *
     * @param request
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<FollowUserInfoVO>}
     * @return
     */
    @GetMapping("/followerUserPage")
    public IPage<FollowUserInfoVO> followerUserPage(@Validated FollowUserInfoPageRequest request) {
        return userFollowService.followerUserPage(request);
    }
}
