package cn.j3code.user.service;

import cn.j3code.user.api.v1.request.RegisterRequest;
import cn.j3code.user.api.v1.request.SendSmsRequest;
import cn.j3code.user.api.v1.vo.WxCodeVO;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.service
 * @createTime 2023/6/11 - 11:16
 * @description
 */
public interface AuthService {
    WxCodeVO getWxCode();

    String scanWxCodeSuccess(String scene);

    String getCaptcha();

    void sendSms(SendSmsRequest request);

    void register(RegisterRequest request);

    String loginBySms(String phone, String smsCode);

    String loginByPassword(String phone, String password);
}
