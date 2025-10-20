package cn.j3code.user.service.impl;

import cn.j3code.config.dto.mq.LikeAndCommentMessageDTO;
import cn.j3code.config.enums.UserCenterMessageTypeEnum;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import cn.j3code.user.api.v1.request.UserMessagePageRequest;
import cn.j3code.user.converter.UserInboxConverter;
import cn.j3code.user.mapper.UserInboxMapper;
import cn.j3code.user.po.UserInbox;
import cn.j3code.user.service.UserInboxService;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class UserInboxServiceImpl extends ServiceImpl<UserInboxMapper, UserInbox>
        implements UserInboxService {

    private final UserInboxConverter userInboxConverter;

    @Override
    public void saveMessage(LikeAndCommentMessageDTO message) {
        UserInbox userInbox = userInboxConverter.converter(message);
        try {
            save(userInbox);
        } catch (Exception e) {
            // 错误处理
            log.error("插入数据出错：{}", JSON.toJSONString(userInbox));
        }
    }

    @Override
    public Integer getUserLikeCount(Long userId) {
        Long readPositionId = getBaseMapper().getUserMessageReadPosition(UserCenterMessageTypeEnum.LIKE, userId);
        return getBaseMapper().getUserMessageCount(UserCenterMessageTypeEnum.LIKE, userId, readPositionId);
    }

    @Override
    public Integer getCommentCount(Long userId) {
        Long readPositionId = getBaseMapper().getUserMessageReadPosition(UserCenterMessageTypeEnum.COMMENT, userId);
        return getBaseMapper().getUserMessageCount(UserCenterMessageTypeEnum.COMMENT, userId, readPositionId);
    }

    @Override
    public IPage<UserMessageVO> page(UserMessagePageRequest request) {
        IPage<UserMessageVO> page = getBaseMapper().page(new Page<UserMessageVO>(request.getCurrent(), request.getSize()), request);

        if (CollectionUtils.isEmpty(page.getRecords())) {
            return page;
        }
        // 记录一下消息读取位置，默认进来就把全部消息读完了，类似掘金
        if (request.getCurrent() == 1) {
            if (Objects.isNull(page.getRecords().get(0).getReadPositionId()) ||
                    page.getRecords().get(0).getReadPositionId() == 0) {
                lambdaUpdate()
                        .set(UserInbox::getReadPositionId, page.getRecords().get(0).getId())
                        .eq(UserInbox::getToUserId, request.getUserId())
                        .eq(UserInbox::getId, page.getRecords().get(0).getId())
                        .update();
            }
        }
        return page;
    }

    @Override
    public Integer getFollowCount(Long userId) {
        Long readPositionId = getBaseMapper().getUserMessageReadPosition(UserCenterMessageTypeEnum.FOLLOW, userId);
        return getBaseMapper().getUserMessageCount(UserCenterMessageTypeEnum.FOLLOW, userId, readPositionId);
    }
}




