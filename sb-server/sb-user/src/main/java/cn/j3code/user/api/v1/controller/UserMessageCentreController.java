package cn.j3code.user.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import cn.j3code.user.api.v1.request.SysOutboxPageRequest;
import cn.j3code.user.api.v1.request.UserMessagePageRequest;
import cn.j3code.user.api.v1.vo.MessageStatisticsVO;
import cn.j3code.user.api.v1.vo.SysOutboxVO;
import cn.j3code.user.service.SysOutboxService;
import cn.j3code.user.service.UserMessageCentreService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @folder 用户端/消息中心
 * @package cn.j3code.user.api.v1.controller
 * @createTime 2023/8/24 - 14:24
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/userMessageCentre")
public class UserMessageCentreController {

    private final UserMessageCentreService userMessageCentreService;
    private final SysOutboxService sysOutboxService;

    /**
     * 用户未读消息统计
     *
     * @return
     */
    @GetMapping("/messageStatistics")
    public MessageStatisticsVO messageStatistics() {
        return userMessageCentreService.messageStatistics();
    }


    /**
     * 用户分页获取点赞/评论消息
     *
     * @param request
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<UserMessageVO>}
     * @return
     */
    @GetMapping("/page")
    public IPage<UserMessageVO> page(UserMessagePageRequest request) {
        return userMessageCentreService.page(request);
    }

    /**
     * 用户分页获取系统消息
     *
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<SysOutboxVO>}
     * @return
     */
    @GetMapping("/sysPage")
    public IPage<SysOutboxVO> sysPage(SysOutboxPageRequest request) {
        return sysOutboxService.lookSysPage(request);
    }
}
