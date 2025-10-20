package cn.j3code.user.service;

import cn.j3code.config.dto.mq.LikeAndCommentMessageDTO;
import cn.j3code.user.api.v1.request.UserMessagePageRequest;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import cn.j3code.user.po.UserInbox;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface UserInboxService extends IService<UserInbox> {

    void saveMessage(LikeAndCommentMessageDTO message);

    Integer getUserLikeCount(Long userId);

    Integer getCommentCount(Long userId);

    IPage<UserMessageVO> page(UserMessagePageRequest request);

    Integer getFollowCount(Long userId);
}
