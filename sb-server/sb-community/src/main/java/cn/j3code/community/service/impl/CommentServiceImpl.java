package cn.j3code.community.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.request.MerchantCommodityCommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentListVO;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.api.v1.vo.CommodityCommentVO;
import cn.j3code.community.bo.ItemLikeBO;
import cn.j3code.community.client.feign.CommodityFeignClient;
import cn.j3code.community.client.feign.UserFeignClient;
import cn.j3code.community.mq.producer.LikeAndCommentMessageProducer;
import cn.j3code.community.po.CommodityComment;
import cn.j3code.community.po.Like;
import cn.j3code.community.po.PostCommentChild;
import cn.j3code.community.po.PostCommentParent;
import cn.j3code.community.service.*;
import cn.j3code.config.enums.CommentTypeEnum;
import cn.j3code.config.enums.UserCenterMessageTypeEnum;
import cn.j3code.config.enums.UserCenterServiceMessageTypeEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.util.MyTransactionTemplate;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.util.SnowFlakeUtil;
import cn.j3code.config.vo.feign.commodity.CommodityVO;
import cn.j3code.config.vo.feign.user.UserVO;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.metadata.IPage;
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
 * @author J3
 * @package cn.j3code.community.service.impl
 * @createTime 2023/8/7 - 16:07
 * @description
 */
@Slf4j
@AllArgsConstructor
@Service
public class CommentServiceImpl implements CommentService {

    private final CommodityCommentService commodityCommentService;
    private final PostCommentParentService postCommentParentService;
    private final PostCommentChildService postCommentChildService;
    private final PostService postService;
    private final LikeService likeService;
    private final UserFeignClient userFeignClient;
    private final CommodityFeignClient commodityFeignClient;
    private final TransactionTemplate transactionTemplate;
    private final RedisTemplate<String, Object> redisTemplate;
    private final LikeAndCommentMessageProducer likeAndCommentMessageProducer;

    @Override
    public CommentListVO page(CommentPageRequest request) {
        CommentListVO vo = null;
        // 统一获取评论信息
        switch (request.getType()) {
            case COMMODITY:
                vo = commodityCommentService.page(request);
                break;
            case POST_COMMENT:
                vo = postService.commentPage(request);
                break;
            default:
                throw new SysException("未知的评论类型，数据获取失败！");
        }
        if (Objects.isNull(vo)) {
            return new CommentListVO().setCommentTotal(0L);
        }

        if (vo.getCommentPageData().getRecords().size() == 0) {
            return vo;
        }

        // 统一填充用户信息
        Set<Long> userIds = new HashSet<>();
        vo.getCommentPageData().getRecords().forEach(one -> {
            userIds.add(one.getUserId());
            one.getChildCommentPage().getRecords().forEach(two -> {
                userIds.add(two.getUserId());
                // 二级评论回复的用户信息
                if (Objects.nonNull(two.getReplyId())) {
                    userIds.add(two.getReplyInfo().getUserId());
                }
            });
        });
        // 获取用户信息
        Map<Long, UserVO> userVOMap = userFeignClient.getUserInfoByIds(userIds.toArray(Long[]::new))
                .stream().collect(Collectors.toMap(UserVO::getId, item -> item));
        // 循环填充
        vo.getCommentPageData().getRecords().forEach(one -> {
            one.setAvatarUrl(userVOMap.get(one.getUserId()).getAvatarUrl());
            one.setNickName(userVOMap.get(one.getUserId()).getNickName());
            one.setPublisher(Objects.isNull(SecurityUtil.getUserId()) ? false : SecurityUtil.getUserId().equals(one.getUserId()));
            if (Objects.nonNull(one.getChildCommentPage())) {
                one.getChildCommentPage().getRecords().forEach(two -> {
                    two.setAvatarUrl(userVOMap.get(two.getUserId()).getAvatarUrl());
                    two.setNickName(userVOMap.get(two.getUserId()).getNickName());
                    two.setPublisher(Objects.isNull(SecurityUtil.getUserId()) ? false : SecurityUtil.getUserId().equals(two.getUserId()));

                    // 回复的用户信息
                    if (Objects.nonNull(two.getReplyId())) {
                        two.getReplyInfo().setAvatarUrl(userVOMap.get(two.getReplyInfo().getUserId()).getAvatarUrl());
                        two.getReplyInfo().setNickName(userVOMap.get(two.getReplyInfo().getUserId()).getNickName());
                    }
                });
            }
        });

        return vo;
    }

    @Override
    public IPage<CommentVO> twoPage(CommentPageRequest request) {
        if (Objects.isNull(request.getParentId())) {
            throw new SysException("父级评论参数确实，获取数据失败！");
        }

        IPage<CommentVO> voiPage = null;
        // 统一获取评论信息
        switch (request.getType()) {
            case POST_COMMENT:
                voiPage = postService.towCommentPage(request);
                break;
            default:
                throw new SysException("未知的评论类型，数据获取失败！");
        }
        if (CollectionUtils.isEmpty(voiPage.getRecords())) {
            return voiPage;
        }

        // 统一填充用户信息
        Set<Long> userIds = new HashSet<>();
        voiPage.getRecords().forEach(two -> {
            userIds.add(two.getUserId());
            // 二级评论回复的用户信息
            if (Objects.nonNull(two.getReplyId())) {
                userIds.add(two.getReplyInfo().getUserId());
            }
        });

        // 获取用户信息
        Map<Long, UserVO> userVOMap = userFeignClient.getUserInfoByIds(userIds.toArray(Long[]::new))
                .stream().collect(Collectors.toMap(UserVO::getId, item -> item));

        voiPage.getRecords().forEach(two -> {
            two.setAvatarUrl(userVOMap.get(two.getUserId()).getAvatarUrl());
            two.setNickName(userVOMap.get(two.getUserId()).getNickName());
            two.setPublisher(Objects.isNull(SecurityUtil.getUserId()) ? false : SecurityUtil.getUserId().equals(two.getUserId()));

            // 回复的用户信息
            if (Objects.nonNull(two.getReplyId())) {
                two.getReplyInfo().setAvatarUrl(userVOMap.get(two.getReplyInfo().getUserId()).getAvatarUrl());
                two.getReplyInfo().setNickName(userVOMap.get(two.getReplyInfo().getUserId()).getNickName());
            }
        });

        return voiPage;
    }

    @Override
    public void syncCommodityCommentLike() {
        // 获取商品评论点赞 key
        List<String> keys = new ArrayList<>(redisTemplate.keys(SbUtil.getItemLikeKey(CommentTypeEnum.COMMODITY.getValue() + ":*")));
        if (CollectionUtils.isEmpty(keys)) {
            return;
        }

        Set<Long> commentIdList = keys.stream().map(key -> Long.valueOf(key.substring(key.lastIndexOf(":") + 1)))
                .collect(Collectors.toSet());

        // 批量查看 redis 评论id，的点赞数据
        ItemLikeBO itemLikeBO = likeService.getItemLikeCount(new ArrayList<>(commentIdList), CommentTypeEnum.COMMODITY, Boolean.TRUE);

        /**
         * 评论id 对应，用户id 和 点赞状态 的 map
         */
        Map<Long, Map<Long, Boolean>> commentToUserLikeMap = itemLikeBO.getItemIdToUserLikeMap();

        // 待修改的评论的点赞数量集合
        List<CommodityComment> updateCommodityCommentList = new ArrayList<>();
        // 待插入的点赞集合
        List<Like> saveLikeList = new ArrayList<>();

        commentToUserLikeMap.forEach((commentId, likeMap) -> {
            CommodityComment updateComment = new CommodityComment();
            updateComment.setId(commentId);
            updateComment.setLikeCount(itemLikeBO.getItemLikeCount().get(commentId));
            updateCommodityCommentList.add(updateComment);

            likeMap.forEach((key, value) -> {
                Like like = new Like();
                like.setId(SnowFlakeUtil.getId());
                like.setItemId(commentId);
                like.setUserId(key);
                like.setLike(value);
                like.setCreateTime(LocalDateTime.now());
                like.setUpdateTime(LocalDateTime.now());
                saveLikeList.add(like);
            });
        });

        Map<Long, CommodityComment> commodityCommentMap = commodityCommentService.lambdaQuery()
                .in(CommodityComment::getId, commentToUserLikeMap.keySet()).list()
                .stream().collect(Collectors.toMap(CommodityComment::getId, item -> item));
        // 点赞数量等于 数据库 + redis
        updateCommodityCommentList.forEach(item ->
                item.setLikeCount(item.getLikeCount() + commodityCommentMap.get(item.getId()).getLikeCount()));

        String format = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        log.info(format + "-同步点赞数据：updateCommodityCommentList={}，saveLikeList={}",
                JSON.toJSONString(updateCommodityCommentList),
                JSON.toJSONString(saveLikeList));

        // 修改数据库
        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            CollUtil.split(updateCommodityCommentList, 100).forEach(commodityCommentService::updateBatchById);
            CollUtil.split(saveLikeList, 100).forEach(likeService::saveOrUpdateByDuplicate);
        }, format + "-同步商品评论点赞逻辑出错！");

        // 发送商品评论点赞MQ消息
        likeAndCommentMessageProducer.sendLikeMQMessage(
                UserCenterMessageTypeEnum.LIKE,
                UserCenterServiceMessageTypeEnum.COMMODITY,
                commodityCommentMap.values().stream().collect(Collectors.toMap(CommodityComment::getId, CommodityComment::getUserId)),
                saveLikeList);
    }

    @Override
    public void syncPostCommentLike() {
        // 获取商品评论点赞 key
        List<String> keys = new ArrayList<>(redisTemplate.keys(SbUtil.getItemLikeKey(CommentTypeEnum.POST_COMMENT.getValue() + ":*")));
        if (CollectionUtils.isEmpty(keys)) {
            return;
        }

        Set<Long> commentIdList = keys.stream().map(key -> Long.valueOf(key.substring(key.lastIndexOf(":") + 1)))
                .collect(Collectors.toSet());

        // 批量查看 redis 评论id，的点赞数据
        ItemLikeBO itemLikeBO = likeService.getItemLikeCount(new ArrayList<>(commentIdList), CommentTypeEnum.POST_COMMENT, Boolean.TRUE);
        Map<Long, Integer> itemLikeCount = itemLikeBO.getItemLikeCount();

        // 待修改的评论的点赞数量集合
        List<PostCommentParent> updateOnePostCommentList = new ArrayList<>();
        List<PostCommentChild> updateTwoPostCommentList = new ArrayList<>();

        itemLikeCount.forEach((commentId, likeCount) -> {
            PostCommentParent one = new PostCommentParent();
            one.setId(commentId);
            one.setLikeCount(likeCount);
            updateOnePostCommentList.add(one);

            PostCommentChild two = new PostCommentChild();
            two.setId(commentId);
            two.setLikeCount(one.getLikeCount());
            updateTwoPostCommentList.add(two);
        });

        // 待插入的点赞集合
        List<Like> saveLikeList = new ArrayList<>();

        /**
         * 评论id 对应，用户id 和 点赞状态 的 map
         */
        Map<Long, Map<Long, Boolean>> commentToUserLikeMap = itemLikeBO.getItemIdToUserLikeMap();

        commentToUserLikeMap.forEach((commentId, likeMap) -> {
            likeMap.forEach((key, value) -> {
                Like like = new Like();
                like.setId(SnowFlakeUtil.getId());
                like.setItemId(commentId);
                like.setUserId(key);
                like.setLike(value);
                like.setCreateTime(LocalDateTime.now());
                like.setUpdateTime(LocalDateTime.now());
                saveLikeList.add(like);
            });
        });

        Map<Long, PostCommentParent> onePostCommentMap = postCommentParentService.lambdaQuery()
                .in(PostCommentParent::getId, commentToUserLikeMap.keySet()).list()
                .stream().collect(Collectors.toMap(PostCommentParent::getId, item -> item));

        Map<Long, PostCommentChild> towPostCommentMap = postCommentChildService.lambdaQuery()
                .in(PostCommentChild::getId, commentToUserLikeMap.keySet()).list()
                .stream().collect(Collectors.toMap(PostCommentChild::getId, item -> item));

        // 点赞数量等于 数据库 + redis
        updateOnePostCommentList.forEach(item -> {
            Integer count = Objects.isNull(onePostCommentMap.get(item.getId())) ? 0 : onePostCommentMap.get(item.getId()).getLikeCount();
            item.setLikeCount(item.getLikeCount() + count);
        });
        updateTwoPostCommentList.forEach(item -> {
            Integer count = Objects.isNull(towPostCommentMap.get(item.getId())) ? 0 : towPostCommentMap.get(item.getId()).getLikeCount();
            item.setLikeCount(item.getLikeCount() + count);
        });

        String format = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        log.info(format + "-同步点赞数据：updateOnePostCommentList={}，updateTwoPostCommentList={}，saveLikeList={}",
                JSON.toJSONString(updateOnePostCommentList),
                JSON.toJSONString(updateTwoPostCommentList),
                JSON.toJSONString(saveLikeList));

        // 修改数据库
        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            CollUtil.split(updateOnePostCommentList, 100).forEach(postCommentParentService::updateBatchById);
            CollUtil.split(updateTwoPostCommentList, 100).forEach(postCommentChildService::updateBatchById);
            CollUtil.split(saveLikeList, 100).forEach(likeService::saveOrUpdateByDuplicate);
        }, format + "-同步帖子评论点赞逻辑出错！");


        // 发送帖子评论点赞MQ消息

        // 一级
        likeAndCommentMessageProducer.sendLikeMQMessage(
                UserCenterMessageTypeEnum.LIKE,
                UserCenterServiceMessageTypeEnum.POST_ONE_COMMENT,
                onePostCommentMap.values().stream().collect(Collectors.toMap(PostCommentParent::getId, PostCommentParent::getUserId)),
                saveLikeList.stream().filter(like -> onePostCommentMap.containsKey(like.getItemId())).collect(Collectors.toList()));

        // 二级
        likeAndCommentMessageProducer.sendLikeMQMessage(
                UserCenterMessageTypeEnum.LIKE,
                UserCenterServiceMessageTypeEnum.POST_TWO_COMMENT,
                towPostCommentMap.values().stream().collect(Collectors.toMap(PostCommentChild::getId, PostCommentChild::getUserId)),
                saveLikeList.stream().filter(like -> towPostCommentMap.containsKey(like.getItemId())).collect(Collectors.toList()));
    }

    @Override
    public IPage<CommodityCommentVO> commodityCommentPageByMerchantRole(MerchantCommodityCommentPageRequest request) {
        // 初始化查询参数
        initQuery(request);
        // 分页查询
        IPage<CommodityCommentVO> page = commodityCommentService.commodityCommentPageByMerchantRole(request);
        // 填充缺失数据
        fillData(page.getRecords());
        return page;
    }

    private void fillData(List<CommodityCommentVO> commodityCommentVOList) {
        // 获取用户信息
        Map<Long, UserVO> userVOMap = userFeignClient
                .getUserInfoByIds(commodityCommentVOList.stream().map(CommodityCommentVO::getUserId).toArray(Long[]::new))
                .stream().collect(Collectors.toMap(UserVO::getId, item -> item));
        // 获取商品信息
        Map<Long, CommodityVO> commodityVOMap = commodityFeignClient
                .getCommodityListByIds(commodityCommentVOList.stream().map(CommodityCommentVO::getCommodityId).toArray(Long[]::new))
                .stream().collect(Collectors.toMap(CommodityVO::getId, item -> item));

        commodityCommentVOList.forEach(comment -> {
            comment.setNickName(userVOMap.get(comment.getUserId()).getNickName());
            comment.setCommodityName(commodityVOMap.get(comment.getCommodityId()).getName());
        });
    }

    private void initQuery(MerchantCommodityCommentPageRequest request) {
        // 存在用户昵称，则转换成用户id
        if (StringUtils.isNotBlank(request.getNickName())) {
            List<UserVO> userInfoList = userFeignClient.getUserInfoByNickName(request.getNickName());
            if (CollectionUtils.isNotEmpty(userInfoList)) {
                request.setUserIdList(userInfoList.stream().map(UserVO::getId).collect(Collectors.toList()));
            }
        }
    }
}
