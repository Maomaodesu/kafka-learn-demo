package cn.j3code.user.mapper;

import cn.j3code.config.enums.UserCenterMessageTypeEnum;
import cn.j3code.user.api.v1.request.UserMessagePageRequest;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import cn.j3code.user.po.UserInbox;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

/**
 * @Entity cn.j3code.user.po.UserInbox
 */
public interface UserInboxMapper extends BaseMapper<UserInbox> {
    Long getUserMessageReadPosition(@Param("type") UserCenterMessageTypeEnum type, @Param("userId") Long userId);

    Integer getUserMessageCount(@Param("type") UserCenterMessageTypeEnum type, @Param("userId") Long userId, @Param("readPositionId") Long readPositionId);

    IPage<UserMessageVO> page(@Param("page") Page<UserMessageVO> page, @Param("request") UserMessagePageRequest request);
}




