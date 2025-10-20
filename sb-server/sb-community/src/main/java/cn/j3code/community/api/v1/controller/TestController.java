package cn.j3code.community.api.v1.controller;

import cn.hutool.core.util.IdUtil;
import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.community.mq.producer.LikeAndCommentMessageProducer;
import cn.j3code.community.schedule.CommentSchedule;
import cn.j3code.community.schedule.PostLikeSchedule;
import cn.j3code.community.service.UserFollowService;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.dto.mq.LikeAndCommentMessageDTO;
import cn.j3code.config.vo.feign.community.FollowVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.api.v1.controller
 * @createTime 2023/8/16 - 23:39
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.OPEN + "/test")
public class TestController {

    private final CommentSchedule commentSchedule;
    private final PostLikeSchedule postLikeSchedule;
    private final LikeAndCommentMessageProducer likeAndCommentMessageProducer;
    private final UserFollowService userFollowService;

    @GetMapping("/syncPostCommentLikeTest")
    public void syncPostCommentLikeTest() {
        commentSchedule.syncPostCommentLike();
    }

    @GetMapping("/postLikeScheduleTest")
    public void postLikeScheduleTest() {
        postLikeSchedule.syncPostLike();
    }

    @GetMapping("/likeAndCommentMessageTest")
    public void likeAndCommentMessageTest() {
        List<LikeAndCommentMessageDTO> dtos = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            LikeAndCommentMessageDTO messageDTO = new LikeAndCommentMessageDTO();
            messageDTO.setUuid(IdUtil.randomUUID());
            dtos.add(messageDTO);
        }
        likeAndCommentMessageProducer.send(dtos);
    }

    @GetMapping("/userFollowInfo")
    public FollowVO userFollowInfo(@RequestParam("id") Long id) {
        return userFollowService.userFollowInfo(id, 0L);
    }
}
