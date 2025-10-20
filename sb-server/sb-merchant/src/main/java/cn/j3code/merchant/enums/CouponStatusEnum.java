package cn.j3code.merchant.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

/**
 * @author J3
 * @package cn.j3code.merchant.enums
 * @createTime 2023/9/13 - 11:38
 * @description
 */
@Getter
public enum CouponStatusEnum {

    NOT_START(1, "未开始"),

    /**
     * 锁定中，表示商家不可对这个优惠券做修改操作
     * 锁定的时间范围是再，开始 和 结束 时间的 前 和 后 五分钟内不可修改优惠券信息
     * 目前：为了数据安全
     */
    LOCK(2, "锁定中"),

    START(3, "进行中"),

    END(4, "已结束"),
    ;

    @EnumValue
    private Integer value;

    private String description;

    CouponStatusEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }
}
