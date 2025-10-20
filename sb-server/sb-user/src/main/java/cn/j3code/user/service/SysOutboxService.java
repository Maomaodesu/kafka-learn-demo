package cn.j3code.user.service;

import cn.j3code.user.api.v1.request.SysOutboxPageRequest;
import cn.j3code.user.api.v1.vo.SysOutboxVO;
import cn.j3code.user.po.SysOutbox;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface SysOutboxService extends IService<SysOutbox> {
    IPage<SysOutboxVO> page(SysOutboxPageRequest request);

    void add(String content);

    Integer getSysCount(Long userId);

    IPage<SysOutboxVO> lookSysPage(SysOutboxPageRequest request);

}
