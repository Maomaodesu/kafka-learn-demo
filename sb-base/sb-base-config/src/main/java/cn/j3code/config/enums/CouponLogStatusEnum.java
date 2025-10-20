package cn.j3code.config.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

/**
 * @author J3
 * @package cn.j3code.merchant.enums
 * @createTime 2023/9/13 - 14:10
 * @description
 */
@Getter
public enum CouponLogStatusEnum {
    NOT_USE(1, "未使用"),

    /**
     * 已形成最终价格，但是用户并未支付
     */
    IN_USE(2, "使用中"),

    /**
     * 用户支付了，表明使用了
     */
    END_USE(3, "已使用"),

    ;

    @EnumValue
    private Integer value;

    private String description;

    CouponLogStatusEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }
}
