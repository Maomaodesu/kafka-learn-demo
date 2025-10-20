package cn.j3code.user.api.v1.controller.admin;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.user.service.AdminService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @folder 管理员端/管理员认证
 * @package cn.j3code.user.api.v1.controller.admin
 * @createTime 2023/7/11 - 22:04
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.ADMIN_V1 + "/auth")
public class AdminAuthController {

    private final AdminService adminService;

    /**
     * 管理员登录
     * @param username 账户
     * @param password 密码
     * @return token
     */
    @GetMapping("/adminLogin")
    public String adminLogin(@RequestParam("username") String username, @RequestParam("password") String password) {
        return adminService.adminLogin(username, password);
    }

    /**
     * 管理员注销
     */
    @GetMapping("/logOut")
    public void logOut(){
        adminService.logOut();
    }
}
