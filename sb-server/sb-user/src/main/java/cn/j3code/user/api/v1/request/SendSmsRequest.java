package cn.j3code.user.api.v1.request;

import cn.j3code.user.enums.SendSmsTypeEnum;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.user.api.v1.request
 * @createTime 2023/6/28 - 15:27
 * @description
 */
@Data
public class SendSmsRequest {
    /**
     * 电话
     */
    @NotBlank(message = "电话不为空")
    private String phone;
    /**
     * 验证码
     */
    @NotBlank(message = "验证码不为空")
    private String code;
    /**
     * 类型
     */
    @NotNull(message = "类型不为空")
    private SendSmsTypeEnum sendSmsType;
}
