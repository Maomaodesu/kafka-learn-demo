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
public enum PayStatusEnum {

    NOT_PAY(0, "未支付"),

    YES_PAY(1, "已支付"),

    ;

    @EnumValue
    private Integer code;

    private String description;

    PayStatusEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
}
