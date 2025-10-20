package cn.j3code.community.schedule;

import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.community.service.CommentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author J3
 * @package cn.j3code.community.schedule
 * @createTime 2023/8/9 - 11:41
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class CommentSchedule {

    private final CommentService commentService;

    /**
     * 同步商品评论点赞
     */
    @DistributedLock
    @Scheduled(cron = "41 0/6 * * * ?")
    public void syncCommodityCommentLike(){
        commentService.syncCommodityCommentLike();
    }

    /**
     * 同步帖子评论点赞
     */
    @DistributedLock
    @Scheduled(cron = "51 0/7 * * * ?")
    public void syncPostCommentLike(){
        commentService.syncPostCommentLike();
    }
}
