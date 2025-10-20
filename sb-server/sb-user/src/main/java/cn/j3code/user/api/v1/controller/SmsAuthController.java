package cn.j3code.user.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.user.api.v1.request.RegisterRequest;
import cn.j3code.user.api.v1.request.SendSmsRequest;
import cn.j3code.user.service.AuthService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author J3
 * @folder 用户端/认证接口/短信验证码认证
 * @package cn.j3code.user.api.v1.controller
 * @createTime 2023/6/26 - 16:25
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/sms/auth")
public class SmsAuthController {

    private final AuthService service;

    /**
     * 用户登录或者注册获取图形验证码
     *
     * @return 图片 Base64 字符串
     */
    @GetMapping("/getCaptcha")
    public String getCaptcha() {
        return service.getCaptcha();
    }

    /**
     * 发送短信验证码
     *
     * @param request 发送短信请求参数
     */
    @PostMapping("/sendSms")
    public void sendSms(@Validated @RequestBody SendSmsRequest request) {
        service.sendSms(request);
    }


    /**
     * 用户注册
     *
     * @param request 请求数据
     */
    @PostMapping("/register")
    public void register(@Validated @RequestBody RegisterRequest request) {
        service.register(request);
    }

    /**
     * 短信登录
     *
     * @param phone   电话
     * @param smsCode 短信验证码
     * @return token
     */
    @GetMapping("/loginBySms")
    public String loginBySms(@RequestParam("phone") String phone, @RequestParam("smsCode") String smsCode) {
        return service.loginBySms(phone, smsCode);
    }

    /**
     * 密码登录
     *
     * @param phone    电话
     * @param password 密码
     * @return token
     */
    @GetMapping("/loginByPassword")
    public String loginByPassword(@RequestParam("phone") String phone, @RequestParam("password") String password) {
        return service.loginByPassword(phone, password);
    }
}
