package cn.j3code.community.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.community.api.v1.request.LikeRequest;
import cn.j3code.community.service.LikeService;
import cn.j3code.config.constant.UrlPrefixConstants;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @folder 用户端/点赞接口
 * @package cn.j3code.community.api.v1.controller
 * @createTime 2023/8/9 - 10:01
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/like")
public class LikeController {

    private final LikeService likeService;

    /**
     * 点赞
     * @param request
     */
    @PostMapping("/")
    public void like(@Validated @RequestBody LikeRequest request) {
        likeService.like(request);
    }
}
