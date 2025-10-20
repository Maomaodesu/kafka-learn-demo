package cn.j3code.user.service.impl;

import cn.j3code.config.util.SecurityUtil;
import cn.j3code.user.api.v1.request.SysOutboxPageRequest;
import cn.j3code.user.api.v1.vo.SysOutboxVO;
import cn.j3code.user.converter.UserInboxConverter;
import cn.j3code.user.mapper.SysOutboxMapper;
import cn.j3code.user.po.SysOutbox;
import cn.j3code.user.service.SysOutboxService;
import cn.j3code.user.service.UserReadSysOutboxService;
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
public class SysOutboxServiceImpl extends ServiceImpl<SysOutboxMapper, SysOutbox>
        implements SysOutboxService {

    private final UserInboxConverter userInboxConverter;
    private final UserReadSysOutboxService userReadSysOutboxService;

    @Override
    public IPage<SysOutboxVO> page(SysOutboxPageRequest request) {
        Page<SysOutbox> page = lambdaQuery()
                .ge(Objects.nonNull(request.getStartTime()), SysOutbox::getCreateTime, request.getStartTime())
                .lt(Objects.nonNull(request.getEndTime()), SysOutbox::getCreateTime, request.getEndTime().plusDays(1))
                .page(new Page<>(request.getCurrent(), request.getSize()));
        return page.convert(userInboxConverter::converter);
    }

    @Override
    public void add(String content) {
        SysOutbox sysOutbox = new SysOutbox();
        sysOutbox.setContent(content);
        save(sysOutbox);
    }

    @Override
    public Integer getSysCount(Long userId) {
        Long readPositionId = getBaseMapper().getSysMessageReadPosition(userId);
        return getBaseMapper().getSysMessageCount(readPositionId);
    }

    @Override
    public IPage<SysOutboxVO> lookSysPage(SysOutboxPageRequest request) {
        Page<SysOutbox> page = lambdaQuery()
                .orderByDesc(SysOutbox::getId)
                .page(new Page<>(request.getCurrent(), request.getSize()));
        IPage<SysOutboxVO> outboxVOIPage = page.convert(userInboxConverter::converter);
        if (CollectionUtils.isEmpty(outboxVOIPage.getRecords())) {
            return outboxVOIPage;
        }
        // 记录一下消息读取位置，默认进来就把全部消息读完了，类似掘金
        if (request.getCurrent() == 1) {
            userReadSysOutboxService.updateReadLog(page.getRecords().get(0).getId(), SecurityUtil.getUserId());
        }
        return outboxVOIPage;
    }
}




