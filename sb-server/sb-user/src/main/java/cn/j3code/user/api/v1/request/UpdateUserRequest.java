package cn.j3code.user.api.v1.request;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.api.v1.request
 * @createTime 2023/7/2 - 11:51
 * @description
 */
@Data
public class UpdateUserRequest {

    /**
     * 头像
     */
    @NotBlank(message = "用户头像不为空")
    private String avatarUrl;

    /**
     * 昵称
     */
    @NotBlank(message = "用户昵称不为空")
    private String nickName;

    @NotBlank(message = "电话不为空")
    private String phone;

    /**
     * 密码
     */
    private String password;

    /**
     * 简介
     */
    private String intro;

    /**
     * true 男,false 女
     */
    private Boolean sex;
}
