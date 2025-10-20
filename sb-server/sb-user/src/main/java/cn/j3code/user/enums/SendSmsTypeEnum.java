package cn.j3code.user.enums;

import lombok.Getter;

/**
 * @author J3
 * @package cn.j3code.user.enums
 * @createTime 2023/6/28 - 15:25
 * @description
 */
@Getter
public enum SendSmsTypeEnum {

    LOGIN("LOGIN", "登录", "1847057"),

    REGISTER("REGISTER", "注册", "1843226"),

    ;

    private String value;

    private String description;

    /**
     * 短信模板id
     */
    private String templateId;

    SendSmsTypeEnum(String value, String description, String templateId) {
        this.value = value;
        this.description = description;
        this.templateId = templateId;
    }
}
