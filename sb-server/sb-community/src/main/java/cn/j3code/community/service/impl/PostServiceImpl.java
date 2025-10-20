package cn.j3code.community.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.j3code.community.api.v1.request.AddPostRequest;
import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.request.PostCommentRequest;
import cn.j3code.community.api.v1.request.PostPageRequest;
import cn.j3code.community.api.v1.vo.CommentListVO;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.api.v1.vo.PostVO;
import cn.j3code.community.api.v1.vo.UserPostStatisticsVO;
import cn.j3code.community.bo.ItemLikeBO;
import cn.j3code.community.client.feign.UserFeignClient;
import cn.j3code.community.converter.CommentConverter;
import cn.j3code.community.converter.PostConverter;
import cn.j3code.community.mapper.PostMapper;
import cn.j3code.community.mq.producer.LikeAndCommentMessageProducer;
import cn.j3code.community.po.Like;
import cn.j3code.community.po.Post;
import cn.j3code.community.po.PostCommentChild;
import cn.j3code.community.po.PostCommentParent;
import cn.j3code.community.service.PostCommentChildService;
import cn.j3code.community.service.PostCommentParentService;
import cn.j3code.community.service.PostService;
import cn.j3code.config.dto.mq.LikeAndCommentMessageDTO;
import cn.j3code.config.enums.CommentTypeEnum;
import cn.j3code.config.enums.UserCenterMessageTypeEnum;
import cn.j3code.config.enums.UserCenterServiceMessageTypeEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.util.MyTransactionTemplate;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.util.SnowFlakeUtil;
import cn.j3code.config.vo.feign.user.UserVO;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;


/**
 * @author J3code
 * @description 针对表【sb_post】的数据库操作Service实现
 * @createDate 2023-08-13 17:53:32
 */
@Slf4j
@AllArgsConstructor
@Service
public class PostServiceImpl extends ServiceImpl<PostMapper, Post>
        implements PostService {

    private final PostConverter postConverter;
    private final CommentConverter commentConverter;
    private final PostCommentParentService postCommentParentService;
    private final PostCommentChildService postCommentChildService;
    private final UserFeignClient userFeignClient;
    private final LikeServiceImpl likeService;
    private final RedisTemplate<String, Object> redisTemplate;
    private final TransactionTemplate transactionTemplate;
    private final LikeAndCommentMessageProducer likeAndCommentMessageProducer;

    @Override
    public PostVO add(AddPostRequest request) {
        Post post = postConverter.converter(request);
        post.setUserId(SecurityUtil.getUserId());
        save(post);

        PostVO postVO = postConverter.converter(post);
        postVO.setLike(Boolean.FALSE);
        postVO.setLikeCount(0);
        return postVO;
    }

    @Override
    public IPage<PostVO> page(PostPageRequest request) {
        IPage<PostVO> voiPage = null;
        if (StringUtils.isNotBlank(request.getColumn()) && request.getColumn().contains("likeCount")) {
            voiPage = getBaseMapper().pageLikeCount(new Page<>(request.getCurrent(), request.getSize()), request);
        } else {
            voiPage = getBaseMapper().page(new Page<>(request.getCurrent(), request.getSize()), request);
        }
        Set<Long> userIds = voiPage.getRecords().stream().map(Post::getUserId).collect(Collectors.toSet());
        if (CollectionUtils.isEmpty(userIds)) {
            return voiPage;
        }
        Map<Long, UserVO> userVOMap = userFeignClient.getUserInfoByIds(userIds.toArray(Long[]::new))
                .stream().collect(Collectors.toMap(UserVO::getId, item -> item));

        // 用户评论点赞状态
        Map<Long, Boolean> itemIdToLikeMap = likeService.getItemLikeState(voiPage.getRecords().stream().map(PostVO::getId).collect(Collectors.toList()), CommentTypeEnum.POST);
        // redis 中评论点赞数量
        Map<Long, Integer> itemIdToLikeCountMap = likeService.getItemLikeCount(voiPage.getRecords().stream().map(PostVO::getId).collect(Collectors.toList()), CommentTypeEnum.POST, Boolean.FALSE)
                .getItemLikeCount();

        // 填充评论点赞数量及当前用户点赞状态，用户信息
        voiPage.getRecords().forEach(postVO -> {
            postVO.setLikeCount(postVO.getLikeCount() + itemIdToLikeCountMap.get(postVO.getId()));
            postVO.setLike(itemIdToLikeMap.get(postVO.getId()));

            postVO.setAvatarUrl(userVOMap.get(postVO.getUserId()).getAvatarUrl());
            postVO.setNickName(userVOMap.get(postVO.getUserId()).getNickName());

            postVO.setCommentCount(getBaseMapper().getPostCommentCount(postVO.getId()));
        });

        return voiPage;
    }

    @Override
    public UserPostStatisticsVO userPostStatistics() {
        return new UserPostStatisticsVO()
                .setPostCount(lambdaQuery().eq(Post::getUserId, SecurityUtil.getUserId()).count().intValue())
                .setPostLikeCount(getBaseMapper().getUserPostLikeCount(SecurityUtil.getUserId()));
    }

    @Override
    public void syncPostLike() {
        // 获取帖子点赞 key
        List<String> keys = new ArrayList<>(redisTemplate.keys(SbUtil.getItemLikeKey(CommentTypeEnum.POST.getValue() + ":*")));
        if (CollectionUtils.isEmpty(keys)) {
            return;
        }

        Set<Long> commentIdList = keys.stream().map(key -> Long.valueOf(key.substring(key.lastIndexOf(":") + 1)))
                .collect(Collectors.toSet());

        // 批量查看 redis 评论id，的点赞数据
        ItemLikeBO itemLikeBO = likeService.getItemLikeCount(new ArrayList<>(commentIdList), CommentTypeEnum.POST, Boolean.TRUE);
        Map<Long, Integer> itemLikeCount = itemLikeBO.getItemLikeCount();

        /**
         * 帖子id 对应，用户id 和 点赞状态 的 map
         */
        Map<Long, Map<Long, Boolean>> postToUserLikeMap = itemLikeBO.getItemIdToUserLikeMap();

        // 待修改的评论的点赞数量集合
        List<Post> updatePostList = new ArrayList<>();
        // 待插入的点赞集合
        List<Like> saveLikeList = new ArrayList<>();

        postToUserLikeMap.forEach((postId, likeMap) -> {
            Post post = new Post();
            post.setId(postId);
            post.setLikeCount(itemLikeCount.get(postId));
            updatePostList.add(post);

            likeMap.forEach((key, value) -> {
                Like like = new Like();
                like.setId(SnowFlakeUtil.getId());
                like.setItemId(postId);
                like.setUserId(key);
                like.setLike(value);
                like.setCreateTime(LocalDateTime.now());
                like.setUpdateTime(LocalDateTime.now());
                saveLikeList.add(like);
            });
        });

        Map<Long, Post> postMap = lambdaQuery()
                .in(Post::getId, postToUserLikeMap.keySet()).list()
                .stream().collect(Collectors.toMap(Post::getId, item -> item));
        // 点赞数量等于 数据库 + redis
        updatePostList.forEach(item ->
                item.setLikeCount(item.getLikeCount() + postMap.get(item.getId()).getLikeCount()));

        String format = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        log.info(format + "-同步点赞数据：updatePostList={}，saveLikeList={}",
                JSON.toJSONString(updatePostList),
                JSON.toJSONString(saveLikeList));

        // 修改数据库
        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            CollUtil.split(updatePostList, 100).forEach(this::updateBatchById);
            CollUtil.split(saveLikeList, 100).forEach(likeService::saveOrUpdateByDuplicate);
        }, format + "-同步帖子点赞逻辑出错！");

        // 发送商品评论点赞MQ消息
        likeAndCommentMessageProducer.sendLikeMQMessage(
                UserCenterMessageTypeEnum.LIKE,
                UserCenterServiceMessageTypeEnum.POST,
                postMap.values().stream().collect(Collectors.toMap(Post::getId, Post::getUserId)),
                saveLikeList);
    }

    @Override
    public void delete(Long id) {
        lambdaUpdate()
                .eq(Post::getId, id)
                .eq(Post::getUserId, SecurityUtil.getUserId())
                .remove();
    }

    @Override
    public CommentVO comment(PostCommentRequest request) {
        CommentVO commentVO = null;
        // 区分出一级评论还是二级评论
        if (Objects.isNull(request.getParentId()) && Objects.isNull(request.getReplyId())) {
            // 一级
            commentVO = oneComment(request);
        } else if (Objects.nonNull(request.getParentId()) && Objects.nonNull(request.getReplyId())) {
            // 回复 二级 评论的 二级 评论
            commentVO = twoComment(request);
        } else if (Objects.nonNull(request.getParentId()) && Objects.isNull(request.getReplyId())) {
            // 回复 一级 的 二级 评论
            commentVO = twoComment(request);
        } else {
            throw new SysException("评论参数出错！");
        }

        commentVO.setPublisher(Boolean.TRUE);
        commentVO.setLikeCount(0);
        commentVO.setCreateTime(LocalDateTime.now());
        return commentVO;
    }

    private CommentVO twoComment(PostCommentRequest request) {
        Long toUserId = null;
        if (Objects.nonNull(request.getReplyId())) {
            // 回复 id 不为 null ，表明这个评论是回复 二级 评论 的，所以找到他要评论的信息
            PostCommentChild commentChild = postCommentChildService.getById(request.getReplyId());
            if (Objects.isNull(commentChild)) {
                throw new SysException("该数据不存在，评论失败！");
            }
            toUserId = commentChild.getUserId();
        } else {
            // 到这里，表明回复的是一级评论，所以找到他要评论的信息
            PostCommentParent commentParent = postCommentParentService.getById(request.getParentId());
            if (Objects.isNull(commentParent)) {
                throw new SysException("该数据不存在，评论失败！");
            }
            toUserId = commentParent.getUserId();
        }

        PostCommentChild commentChild = commentConverter.converter(request);
        commentChild.setUserId(SecurityUtil.getUserId());

        postCommentChildService.save(commentChild);

        // 发送帖子二级评论 MQ 消息
        LikeAndCommentMessageDTO messageDTO = new LikeAndCommentMessageDTO();
        messageDTO.setPostId(request.getPostId());
        messageDTO.setItemId(commentChild.getId());
        messageDTO.setMessageType(UserCenterMessageTypeEnum.COMMENT);
        messageDTO.setServiceMessageType(UserCenterServiceMessageTypeEnum.POST_TWO_COMMENT);
        messageDTO.setFromUserId(commentChild.getUserId());
        messageDTO.setContent(commentChild.getContent());
        messageDTO.setToUserId(toUserId);
        likeAndCommentMessageProducer.send(messageDTO);

        return commentConverter.converter(commentChild);
    }

    private CommentVO oneComment(PostCommentRequest request) {
        Post post = getById(request.getPostId());
        if (Objects.isNull(post)) {
            throw new SysException("帖子数据不存在，评论失败！");
        }
        PostCommentParent commentParent = commentConverter.converterToOne(request);
        commentParent.setUserId(SecurityUtil.getUserId());

        postCommentParentService.save(commentParent);

        // 发送帖子一级评论 MQ 消息
        LikeAndCommentMessageDTO messageDTO = new LikeAndCommentMessageDTO();
        messageDTO.setPostId(request.getPostId());
        messageDTO.setItemId(commentParent.getId());
        messageDTO.setMessageType(UserCenterMessageTypeEnum.COMMENT);
        messageDTO.setServiceMessageType(UserCenterServiceMessageTypeEnum.POST_ONE_COMMENT);
        messageDTO.setFromUserId(commentParent.getUserId());
        messageDTO.setContent(commentParent.getContent());
        messageDTO.setToUserId(post.getUserId());
        likeAndCommentMessageProducer.send(messageDTO);

        return commentConverter.converter(commentParent);
    }


    @Override
    public CommentListVO commentPage(CommentPageRequest request) {
        CommentListVO vo = new CommentListVO();
        // 先分页获取所有一级评论
        vo.setCommentPageData(postCommentParentService.oneCommentPage(request));

        if (CollectionUtils.isEmpty(vo.getCommentPageData().getRecords())) {
            return vo;
        }

        // 用户评论点赞状态
        Map<Long, Boolean> itemIdToLikeMap = likeService.getItemLikeState(vo.getCommentPageData().getRecords().stream().map(CommentVO::getId).collect(Collectors.toList()), CommentTypeEnum.POST_COMMENT);
        // redis 中评论点赞数量
        Map<Long, Integer> itemIdToLikeCountMap = likeService.getItemLikeCount(vo.getCommentPageData().getRecords().stream().map(CommentVO::getId).collect(Collectors.toList()), CommentTypeEnum.POST_COMMENT, Boolean.FALSE)
                .getItemLikeCount();

        // 填充评论点赞数量及当前用户点赞状态
        vo.getCommentPageData().getRecords().forEach(parentComment -> {
            parentComment.setLike(itemIdToLikeMap.get(parentComment.getId()));
            parentComment.setLikeCount(parentComment.getLikeCount() + itemIdToLikeCountMap.get(parentComment.getId()));

            // 再分页获取一级评论的二级评论，二级评论默认一页 3 条
            request.setParentId(parentComment.getId());
            request.setSize(3L);
            request.setItemIdBefore(null);
            parentComment.setChildCommentPage(postCommentChildService.twoCommentPage(request));

            if (CollectionUtils.isNotEmpty(parentComment.getChildCommentPage().getRecords())) {
                // 用户评论点赞状态
                Map<Long, Boolean> childItemIdToLikeMap = likeService.getItemLikeState(parentComment.getChildCommentPage().getRecords().stream().map(CommentVO::getId).collect(Collectors.toList()), CommentTypeEnum.POST_COMMENT);
                // redis 中评论点赞数量
                Map<Long, Integer> childIdToLikeCountMap = likeService.getItemLikeCount(parentComment.getChildCommentPage().getRecords().stream().map(CommentVO::getId).collect(Collectors.toList()), CommentTypeEnum.POST_COMMENT, Boolean.FALSE)
                        .getItemLikeCount();

                Set<Long> replyIds = new HashSet<>();
                parentComment.getChildCommentPage().getRecords().forEach(childComment -> {
                    childComment.setLike(childItemIdToLikeMap.get(childComment.getId()));
                    childComment.setLikeCount(childComment.getLikeCount() + childIdToLikeCountMap.get(childComment.getId()));

                    if (Objects.nonNull(childComment.getReplyId())) {
                        replyIds.add(childComment.getReplyId());
                    }
                });

                // 回填二级评论的 回复信息（用户id）
                if (CollectionUtils.isNotEmpty(replyIds)) {
                    Map<Long, PostCommentChild> replyIdMap = postCommentChildService.lambdaQuery()
                            .select(PostCommentChild::getId, PostCommentChild::getUserId, PostCommentChild::getContent)
                            .in(PostCommentChild::getId, replyIds)
                            .list().stream().distinct().collect(Collectors.toMap(PostCommentChild::getId, item -> item));

                    parentComment.getChildCommentPage().getRecords().forEach(childComment -> {
                        if (Objects.nonNull(childComment.getReplyId())) {
                            CommentVO.ReplyInfo replyInfo = new CommentVO.ReplyInfo();
                            replyInfo.setUserId(replyIdMap.get(childComment.getReplyId()).getUserId());
                            replyInfo.setContent(replyIdMap.get(childComment.getReplyId()).getContent());
                            childComment.setReplyInfo(replyInfo);
                        }
                    });
                }

            }
        });

        return vo;
    }

    @Override
    public IPage<CommentVO> towCommentPage(CommentPageRequest request) {
        IPage<CommentVO> voiPage = postCommentChildService.twoCommentPage(request);

        // 回填二级评论的 回复信息（用户id）

        // 获取被回复的评论 id 集合
        Set<Long> replyIds = voiPage.getRecords().stream().map(CommentVO::getReplyId)
                .filter(Objects::nonNull).collect(Collectors.toSet());
        if (CollectionUtils.isEmpty(replyIds)) {
            return voiPage;
        }

        Map<Long, PostCommentChild> replyIdMap = postCommentChildService.lambdaQuery()
                .select(PostCommentChild::getId, PostCommentChild::getUserId, PostCommentChild::getContent)
                .in(PostCommentChild::getId, replyIds)
                .list().stream().distinct().collect(Collectors.toMap(PostCommentChild::getId, item -> item));

        voiPage.getRecords().forEach(childComment -> {
            if (Objects.nonNull(childComment.getReplyId())) {
                CommentVO.ReplyInfo replyInfo = new CommentVO.ReplyInfo();
                replyInfo.setUserId(replyIdMap.get(childComment.getReplyId()).getUserId());
                replyInfo.setContent(replyIdMap.get(childComment.getReplyId()).getContent());
                childComment.setReplyInfo(replyInfo);
            }
        });
        return voiPage;
    }

    @Override
    public IPage<PostVO> mePostPage(PostPageRequest request) {

        if (Objects.isNull(request.getUserId())) {
            request.setUserId(SecurityUtil.getUserId());
        }

        Page<Post> page = lambdaQuery()
                .eq(Post::getUserId, request.getUserId())
                .orderByDesc(Post::getCreateTime)
                .page(new Page<>(request.getCurrent(), request.getSize()));
        IPage<PostVO> postVOIPage = page.convert(postConverter::converter);

        Set<Long> userIds = postVOIPage.getRecords().stream().map(Post::getUserId).collect(Collectors.toSet());
        if (CollectionUtils.isEmpty(userIds)) {
            return postVOIPage;
        }

        Map<Long, UserVO> userVOMap = userFeignClient.getUserInfoByIds(userIds.toArray(Long[]::new))
                .stream().collect(Collectors.toMap(UserVO::getId, item -> item));

        // 填充评论点赞数量及当前用户点赞状态，用户信息
        postVOIPage.getRecords().forEach(postVO -> {
            postVO.setAvatarUrl(userVOMap.get(postVO.getUserId()).getAvatarUrl());
            postVO.setNickName(userVOMap.get(postVO.getUserId()).getNickName());

            postVO.setCommentCount(getBaseMapper().getPostCommentCount(postVO.getId()));
        });

        return postVOIPage;
    }
}



