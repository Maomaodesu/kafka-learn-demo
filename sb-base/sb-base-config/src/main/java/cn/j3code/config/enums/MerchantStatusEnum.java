package cn.j3code.config.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

/**
 * @author J3
 * @package cn.j3code.merchant.enums
 * @createTime 2023/7/3 - 17:21
 * @description
 */
@Getter
public enum MerchantStatusEnum {
    VALIDITY(1, "有效中"),

    INVALID(2, "已过期"),

    ;

    @EnumValue
    private Integer code;

    private String description;

    MerchantStatusEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
}
