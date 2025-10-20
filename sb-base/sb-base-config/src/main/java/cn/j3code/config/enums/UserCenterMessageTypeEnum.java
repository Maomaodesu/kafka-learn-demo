package cn.j3code.config.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

/**
 * @author J3
 * @package cn.j3code.config.enums
 * @createTime 2023/8/23 - 16:38
 * @description
 */
@Getter
public enum UserCenterMessageTypeEnum {
    LIKE(1,"点赞消息"),

    COMMENT(2,"评论消息"),

    FOLLOW(3,"关注消息"),

            ;

    @EnumValue
    private Integer value;

    private String description;

    UserCenterMessageTypeEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }
}
