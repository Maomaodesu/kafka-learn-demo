package cn.j3code.user.mapper;

import cn.j3code.user.po.UserReadSysOutbox;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Entity cn.j3code.user.po.UserReadSysOutbox
 */
public interface UserReadSysOutboxMapper extends BaseMapper<UserReadSysOutbox> {

    void updateReadLog(@Param("readSysOutbox") UserReadSysOutbox readSysOutbox);
}




