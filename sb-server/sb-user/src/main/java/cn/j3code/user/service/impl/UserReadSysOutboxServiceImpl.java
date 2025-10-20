package cn.j3code.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.j3code.user.po.UserReadSysOutbox;
import cn.j3code.user.service.UserReadSysOutboxService;
import cn.j3code.user.mapper.UserReadSysOutboxMapper;
import org.springframework.stereotype.Service;

/**
 *
 */
@Service
public class UserReadSysOutboxServiceImpl extends ServiceImpl<UserReadSysOutboxMapper, UserReadSysOutbox>
        implements UserReadSysOutboxService {

    @Override
    public void updateReadLog(Long sysMessageId, Long userId) {
        UserReadSysOutbox readSysOutbox = new UserReadSysOutbox();
        readSysOutbox.setUserId(userId);
        readSysOutbox.setSysOutboxId(sysMessageId);
        getBaseMapper().updateReadLog(readSysOutbox);
    }
}




