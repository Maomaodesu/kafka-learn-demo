package cn.j3code.config.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.config.enums
 * @createTime 2023/9/3 - 18:17
 * @description
 */
@Getter
public enum FollowStatusEnum {

    FOLLOW(true, "关注"),
    NOT_FOLLOW(false, "取消关注"),


    ;

    @EnumValue
    private Boolean value;

    private String description;

    FollowStatusEnum(Boolean value, String description) {
        this.value = value;
        this.description = description;
    }
}
