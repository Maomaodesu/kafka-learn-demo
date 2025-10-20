package cn.j3code.community.service.impl;

import cn.j3code.community.po.CommodityComment;
import cn.j3code.community.po.PostCommentChild;
import cn.j3code.community.po.PostCommentParent;
import cn.j3code.community.service.*;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.service.impl
 * @createTime 2023/8/24 - 21:27
 * @description
 */
@Service
@Slf4j
@AllArgsConstructor
public class UserMessageServiceImpl implements UserMessageService {

    private final PostService postService;
    private final PostCommentParentService postCommentParentService;
    private final PostCommentChildService postCommentChildService;
    private final CommodityCommentService commodityCommentService;

    @Override
    public List<UserMessageVO> handleLikeMessage(List<UserMessageVO> request) {
        request.stream().collect(Collectors.groupingBy(UserMessageVO::getServiceMessageType))
                .forEach((serviceMessageType, list) -> {
                    switch (serviceMessageType) {
                        case COMMODITY:
                            // 商品评论点赞，获取评论的内容
                            Map<Long, CommodityComment> commodityCommentMap = commodityCommentService.lambdaQuery()
                                    .in(CommodityComment::getId, list.stream().map(UserMessageVO::getItemId).collect(Collectors.toSet()))
                                    .list().stream().collect(Collectors.toMap(CommodityComment::getId, item -> item));
                            list.forEach(item -> item.setContent(commodityCommentMap.get(item.getItemId()).getContent()));
                            break;
                        case POST:
                            // 帖子点赞就不处理了
                            break;
                        case POST_ONE_COMMENT:
                            // 帖子一级评论，获取这个评论
                            Map<Long, PostCommentParent> postCommentParentMap = postCommentParentService.lambdaQuery()
                                    .in(PostCommentParent::getId, list.stream().map(UserMessageVO::getItemId).collect(Collectors.toSet()))
                                    .list().stream().collect(Collectors.toMap(PostCommentParent::getId, item -> item));
                            list.forEach(item -> {
                                item.setPostId(postCommentParentMap.get(item.getItemId()).getItemId());
                                item.setContent(postCommentParentMap.get(item.getItemId()).getContent());
                            });
                            break;
                        case POST_TWO_COMMENT:
                            Map<Long, PostCommentChild> postCommentChildMap = postCommentChildService.lambdaQuery()
                                    .in(PostCommentChild::getId, list.stream().map(UserMessageVO::getItemId).collect(Collectors.toSet()))
                                    .list().stream().collect(Collectors.toMap(PostCommentChild::getId, item -> item));
                            list.forEach(item -> {
                                item.setPostId(postCommentChildMap.get(item.getItemId()).getItemId());
                                item.setContent(postCommentChildMap.get(item.getItemId()).getContent());
                            });
                            break;
                        default:
                    }
                });
        return request;
    }
}
