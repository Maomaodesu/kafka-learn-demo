package cn.j3code.user.service;

import cn.j3code.user.po.UserReadSysOutbox;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface UserReadSysOutboxService extends IService<UserReadSysOutbox> {

    void updateReadLog(Long sysMessageId, Long userId);
}
