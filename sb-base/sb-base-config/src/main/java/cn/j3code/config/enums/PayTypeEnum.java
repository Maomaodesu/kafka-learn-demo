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
public enum PayTypeEnum {

    ALI_PAY(1, "阿里支付"),

    WX_PAY(2, "微信支付"),

    ;

    @EnumValue
    private Integer code;

    private String description;

    PayTypeEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
}
