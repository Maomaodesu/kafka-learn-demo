package cn.j3code.merchant.po;

import cn.j3code.config.enums.PayStatusEnum;
import cn.j3code.config.enums.PayTypeEnum;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sb_merchant_buy_log
 */
@TableName(value ="sb_merchant_buy_log")
@Data
public class MerchantBuyLog implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户 id
     */
    private Long userId;

    /**
     * 订单编号
     */
    private String orderNumber;

    /**
     * 开通年限
     */
    private Integer serviceYear;

    /**
     * 金额
     */
    private BigDecimal money;

    /**
     * 支付状态
     */
    private PayStatusEnum payStatus;

    /**
     * 支付类型
     */
    private PayTypeEnum payType;

    /**
     * 回调url，定时任务回查订单状态，便于成功回调
     */
    private String callbackUrl;

    /**
     * 支付二维码
     */
    private String qrCode;

    /**
     * 二维码过期时间
     */
    private LocalDateTime qrCodeExpirationTime;

    /**
     *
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