package cn.j3code.merchant.po;

import cn.j3code.config.enums.CouponLogStatusEnum;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @TableName sb_coupon_log
 */
@TableName(value = "sb_coupon_log")
@Data
public class CouponLog implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.ASSIGN_ID)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 使用状态
     */
    private CouponLogStatusEnum logStatus;

    /**
     * 订单编号
     */
    private String orderNumber;

    /**
     * 优惠卷id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long couponId;

    /**
     * 商户id
     */
    private Long merchantId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 抵消码
     */
    private String offsetCode;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     *
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}