package cn.j3code.user.service.impl;

import cn.j3code.config.enums.UserCenterMessageTypeEnum;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import cn.j3code.user.api.v1.request.UserMessagePageRequest;
import cn.j3code.user.api.v1.vo.MessageStatisticsVO;
import cn.j3code.user.client.feign.UserMessageFeignClient;
import cn.j3code.user.converter.UserInboxConverter;
import cn.j3code.user.service.SysOutboxService;
import cn.j3code.user.service.UserInboxService;
import cn.j3code.user.service.UserMessageCentreService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author J3
 * @package cn.j3code.user.service.impl
 * @createTime 2023/8/24 - 14:25
 * @description
 */
@Slf4j
@Service
@AllArgsConstructor
public class UserMessageCentreServiceImpl implements UserMessageCentreService {

    private final UserInboxService userInboxService;
    private final UserMessageFeignClient userMessageFeignClient;
    private final UserInboxConverter userInboxConverter;
    private final SysOutboxService sysOutboxService;

    @Override
    public MessageStatisticsVO messageStatistics() {
        MessageStatisticsVO statisticsVO = new MessageStatisticsVO();
        statisticsVO.setLikeCount(userInboxService.getUserLikeCount(SecurityUtil.getUserId()));
        statisticsVO.setCommentCount(userInboxService.getCommentCount(SecurityUtil.getUserId()));
        statisticsVO.setFollowCount(userInboxService.getFollowCount(SecurityUtil.getUserId()));
        statisticsVO.setSysCount(sysOutboxService.getSysCount(SecurityUtil.getUserId()));
        statisticsVO.setTotal(statisticsVO.getLikeCount() + statisticsVO.getCommentCount() + statisticsVO.getSysCount()+ statisticsVO.getFollowCount());
        return statisticsVO;
    }

    @Override
    public IPage<UserMessageVO> page(UserMessagePageRequest request) {
        request.setUserId(SecurityUtil.getUserId());
        request.setMessageTypeValue(request.getMessageType().getValue());
        IPage<UserMessageVO> pageVO = userInboxService.page(request);

        if (CollectionUtils.isEmpty(pageVO.getRecords())) {
            return pageVO;
        }

        if (UserCenterMessageTypeEnum.LIKE.equals(request.getMessageType())) {
            // 点赞消息，填充一下相关信息（商品评论点赞、帖子及帖子评论点赞）
            handleLikeMessage(pageVO.getRecords());
        }
        return pageVO;
    }

    private void handleLikeMessage(List<UserMessageVO> messageVOList) {
        List<UserMessageVO> request = new ArrayList<>();
        for (UserMessageVO messageVO : messageVOList) {
            UserMessageVO requestVO = userInboxConverter.converter(messageVO);
            requestVO.setAvatarUrl(null);
            requestVO.setNickName(null);
            request.add(requestVO);
        }
        List<UserMessageVO> voList = userMessageFeignClient.handleLikeMessage(request);
        Map<Long, UserMessageVO> voMap = voList.stream().collect(Collectors.toMap(UserMessageVO::getId, item -> item));

        messageVOList.forEach(item -> {
            item.setPostId(voMap.get(item.getId()).getPostId());
            item.setContent(voMap.get(item.getId()).getContent());
        });
    }
}
