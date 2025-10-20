package cn.j3code.user.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.user.api.v1.vo.WxCodeVO;
import cn.j3code.user.service.AuthService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @folder 用户端/认证接口/微信扫码认证
 * @package cn.j3code.user.api.v1.controller
 * @createTime 2023/6/10 - 10:49
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/wx/auth")
public class WxAuthController {
    private final AuthService service;

    /**
     * 获取小程序二维码
     *
     * @return 返回图片 base64 字符串
     */
    @GetMapping("/getWxCode")
    public WxCodeVO getWxCode() {
        return service.getWxCode();
    }

    /**
     * 用户扫码成功，点击确认，返回平台 token
     *
     * @param scene 认证 key
     * @return
     */
    @GetMapping("/scanWxCodeSuccess")
    public String scanWxCodeSuccess(@RequestParam("scene") String scene) {
        return service.scanWxCodeSuccess(scene);
    }

}
