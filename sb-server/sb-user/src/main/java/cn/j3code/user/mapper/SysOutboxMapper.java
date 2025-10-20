package cn.j3code.user.mapper;

import cn.j3code.user.po.SysOutbox;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Entity cn.j3code.user.po.SysOutbox
 */
public interface SysOutboxMapper extends BaseMapper<SysOutbox> {

    Long getSysMessageReadPosition(@Param("userId") Long userId);

    Integer getSysMessageCount(@Param("readPositionId") Long readPositionId);
}




