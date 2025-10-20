package cn.j3code.user.api.v1.request;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author J3
 * @package cn.j3code.user.api.v1.request
 * @createTime 2023/6/26 - 18:08
 * @description
 */
@Data
public class RegisterRequest {

    /**
     * 电话
     */
    @NotBlank(message = "电话号码不为空")
    private String phone;

    /**
     * 短信验证码
     */
    @NotBlank(message = "短信验证码不为空")
    private String smsCode;

    /**
     * 密码
     */
    @NotBlank(message = "密码不为空")
    private String password;
}
