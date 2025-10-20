package cn.j3code.config.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

/**
 * @author J3
 * @package cn.j3code.user.enums
 * @createTime 2023/6/26 - 16:44
 * @description
 */
@Getter
public enum SuccessFailStatusEnum {

    SUCCESS(1, "成功"),

    FAIL(0, "失败"),

    ;

    @EnumValue
    private Integer code;

    private String description;

    SuccessFailStatusEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
}
