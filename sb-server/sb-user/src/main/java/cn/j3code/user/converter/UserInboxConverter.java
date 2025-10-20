package cn.j3code.user.converter;

import cn.j3code.config.dto.mq.LikeAndCommentMessageDTO;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import cn.j3code.user.api.v1.vo.SysOutboxVO;
import cn.j3code.user.po.SysOutbox;
import cn.j3code.user.po.UserInbox;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/**
 * @author J3
 * @package cn.j3code.user.converter
 * @createTime 2023/8/24 - 11:01
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface UserInboxConverter {
    UserInbox converter(LikeAndCommentMessageDTO message);

    UserMessageVO converter(UserMessageVO messageVO);

    SysOutboxVO converter(SysOutbox sysOutbox);
}
