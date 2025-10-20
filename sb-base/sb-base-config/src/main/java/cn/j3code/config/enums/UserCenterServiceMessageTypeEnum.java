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
public enum UserCenterServiceMessageTypeEnum {
    COMMODITY(1, "商品评论"),

    POST(2, "帖子"),

    POST_ONE_COMMENT(3, "帖子一级评论"),

    POST_TWO_COMMENT(4, "帖子二级评论"),

    FOLLOW(5, "关注"),

    ;

    @EnumValue
    private Integer value;

    private String description;

    UserCenterServiceMessageTypeEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }
}
