package cn.j3code.community.schedule;

import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.community.service.PostService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author J3
 * @package cn.j3code.community.schedule
 * @createTime 2023/8/9 - 11:40
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class PostLikeSchedule {

    private final PostService postService;

    /**
     * 同步帖子点赞
     */
    @DistributedLock
    @Scheduled(cron = "11 0/9 * * * ?")
    public void syncPostLike(){
        postService.syncPostLike();
    }
}
