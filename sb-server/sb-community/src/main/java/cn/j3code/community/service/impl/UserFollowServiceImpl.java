package cn.j3code.community.service.impl;

import cn.j3code.community.api.v1.request.FollowUserInfoPageRequest;
import cn.j3code.community.api.v1.vo.FollowUserInfoVO;
import cn.j3code.community.client.feign.UserFeignClient;
import cn.j3code.community.converter.FollowConverter;
import cn.j3code.community.mapper.UserFollowMapper;
import cn.j3code.community.mq.producer.LikeAndCommentMessageProducer;
import cn.j3code.community.po.UserFollow;
import cn.j3code.community.po.UserFollower;
import cn.j3code.community.service.UserFollowService;
import cn.j3code.community.service.UserFollowerService;
import cn.j3code.config.dto.mq.LikeAndCommentMessageDTO;
import cn.j3code.config.enums.FollowStatusEnum;
import cn.j3code.config.enums.UserCenterMessageTypeEnum;
import cn.j3code.config.enums.UserCenterServiceMessageTypeEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.util.MyTransactionTemplate;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.util.SnowFlakeUtil;
import cn.j3code.config.vo.feign.community.FollowVO;
import cn.j3code.config.vo.feign.user.UserVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author J3code
 * @description 针对表【sb_user_follow】的数据库操作Service实现
 * @createDate 2023-09-03 11:28:47
 */
@Slf4j
@AllArgsConstructor
@Service
public class UserFollowServiceImpl extends ServiceImpl<UserFollowMapper, UserFollow>
        implements UserFollowService {

    private final UserFollowerService userFollowerService;
    private final TransactionTemplate transactionTemplate;
    private final FollowConverter followConverter;
    private final UserFeignClient userFeignClient;
    private final LikeAndCommentMessageProducer likeAndCommentMessageProducer;

    @Override
    public void follow(Long userId, FollowStatusEnum status) {
        if (userId.equals(SecurityUtil.getUserId())) {
            throw new SysException("真坏，自己还要关注嘛！");
        }

        // 关注对象
        UserFollow follow = new UserFollow();
        follow.setStatus(status.getValue());
        // 我关注了 userId
        follow.setUserId(SecurityUtil.getUserId());
        follow.setFollowUserId(userId);
        follow.setCreateTime(LocalDateTime.now());
        follow.setUpdateTime(LocalDateTime.now());

        // 粉丝对象
        UserFollower follower = new UserFollower();
        follower.setStatus(status.getValue());
        // 我是 userId 的粉丝
        follower.setFollowerId(SecurityUtil.getUserId());
        follower.setUserId(userId);

        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            // 保存关注对象
            getBaseMapper().follow(follow);
            // 保存粉丝对象
            userFollowerService.follower(follower);
        }, status.getDescription() + "失败，稍后重试！");

        if (FollowStatusEnum.NOT_FOLLOW.equals(status)) {
            return;
        }
        // 发送 关注 消息
        LikeAndCommentMessageDTO messageDTO = new LikeAndCommentMessageDTO();
        messageDTO.setPostId(null);
        messageDTO.setItemId(SnowFlakeUtil.getId());
        messageDTO.setMessageType(UserCenterMessageTypeEnum.FOLLOW);
        messageDTO.setServiceMessageType(UserCenterServiceMessageTypeEnum.FOLLOW);
        messageDTO.setFromUserId(SecurityUtil.getUserId());
        messageDTO.setContent(null);
        messageDTO.setToUserId(userId);
        likeAndCommentMessageProducer.send(messageDTO);
    }

    @Override
    public FollowVO userFollowInfo(Long id, Long userId) {
        FollowVO followVO = new FollowVO();
        List<Long> vos = getBaseMapper().userFollowInfo(id, userId);

        followVO.setFollowCount(vos.get(0));
        followVO.setFollowerCount(vos.get(1));
        followVO.setFollow(vos.get(2) > 0);
        return followVO;
    }

    @Override
    public IPage<FollowUserInfoVO> followUserPage(FollowUserInfoPageRequest request) {
        Page<UserFollow> page = lambdaQuery()
                .eq(UserFollow::getStatus, Boolean.TRUE)
                .eq(UserFollow::getUserId, request.getUserId())
                .page(new Page<>(request.getCurrent(), request.getSize()));
        if (CollectionUtils.isEmpty(page.getRecords())) {
            return new Page<>();
        }

        List<UserVO> userInfoByIds = userFeignClient.getUserInfoByIds(page.getRecords().stream().map(UserFollow::getFollowUserId).toArray(Long[]::new));
        List<FollowUserInfoVO> followUserInfoVOList = userInfoByIds.stream().map(userVO -> {
            FollowUserInfoVO followUserInfoVO = new FollowUserInfoVO();
            followUserInfoVO.setUserId(userVO.getId());
            followUserInfoVO.setAvatarUrl(userVO.getAvatarUrl());
            followUserInfoVO.setNickName(userVO.getNickName());
            return followUserInfoVO;
        }).collect(Collectors.toList());

        IPage<FollowUserInfoVO> pageVo = new Page<>();
        pageVo.setCurrent(page.getCurrent());
        pageVo.setPages(page.getPages());
        pageVo.setSize(page.getSize());
        pageVo.setTotal(page.getTotal());
        pageVo.setRecords(followUserInfoVOList);
        return pageVo;
    }

    @Override
    public IPage<FollowUserInfoVO> followerUserPage(FollowUserInfoPageRequest request) {
        Page<UserFollower> page = userFollowerService.lambdaQuery()
                .eq(UserFollower::getStatus, Boolean.TRUE)
                .eq(UserFollower::getUserId, request.getUserId())
                .page(new Page<>(request.getCurrent(), request.getSize()));
        if (CollectionUtils.isEmpty(page.getRecords())) {
            return new Page<>();
        }

        List<UserVO> userInfoByIds = userFeignClient.getUserInfoByIds(page.getRecords().stream().map(UserFollower::getFollowerId).toArray(Long[]::new));
        List<FollowUserInfoVO> followUserInfoVOList = userInfoByIds.stream().map(userVO -> {
            FollowUserInfoVO followUserInfoVO = new FollowUserInfoVO();
            followUserInfoVO.setUserId(userVO.getId());
            followUserInfoVO.setAvatarUrl(userVO.getAvatarUrl());
            followUserInfoVO.setNickName(userVO.getNickName());
            return followUserInfoVO;
        }).collect(Collectors.toList());

        IPage<FollowUserInfoVO> pageVo = new Page<>();
        pageVo.setCurrent(page.getCurrent());
        pageVo.setPages(page.getPages());
        pageVo.setSize(page.getSize());
        pageVo.setTotal(page.getTotal());
        pageVo.setRecords(followUserInfoVOList);
        return pageVo;
    }
}




