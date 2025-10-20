package cn.j3code.user.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.user.api.v1.request.UpdateUserRequest;
import cn.j3code.user.api.v1.vo.UserVO;
import cn.j3code.user.service.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @folder 用户端/用户接口
 * @package cn.j3code.user.api.v1.controller
 * @createTime 2023/7/2 - 11:36
 * @description 用户控制器
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/user")
public class UserController {
    private final UserService service;

    /**
     * 用户注销
     */
    @GetMapping("/logOut")
    public void logOut(){
        service.logOut();
    }

    /**
     * 获取当前登录用户的信息
     * @return
     */
    @GetMapping("/info")
    public UserVO info(){
        return service.info();
    }
    /**
     * 根据id获取用户的信息
     * @return
     */
    @GetMapping("/infoById")
    public UserVO infoById(@RequestParam("id") Long id){
        return service.infoById(id);
    }

    /**
     * 修改用户信息
     * @param request 请求体
     */
    @PostMapping("/updateInfo")
    public void updateInfo(@Validated @RequestBody UpdateUserRequest request){
        service.updateInfo(request);
    }

}
