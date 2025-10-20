package cn.j3code.user.api.v1.controller.admin;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.user.api.v1.request.SysOutboxPageRequest;
import cn.j3code.user.api.v1.vo.SysOutboxVO;
import cn.j3code.user.service.SysOutboxService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @folder 管理员端/系统消息
 * @package cn.j3code.user.api.v1.controller.admin
 * @createTime 2023/8/25 - 15:06
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.ADMIN_V1 + "/sysOutbox")
public class SysOutboxController {

    private final SysOutboxService sysOutboxService;

    /**
     * 分页获取系统消息
     *
     * @param request
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<SysOutboxVO>}
     * @return
     */
    @GetMapping("/page")
    public IPage<SysOutboxVO> page(SysOutboxPageRequest request) {
        return sysOutboxService.page(request);
    }

    /**
     * 发布系统消息
     *
     * @param content
     */
    @GetMapping("/add")
    public void add(@RequestParam("content") String content) {
        sysOutboxService.add(content);
    }
}
