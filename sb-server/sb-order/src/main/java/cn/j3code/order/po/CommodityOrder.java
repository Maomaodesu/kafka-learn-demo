package cn.j3code.order.po;

import cn.j3code.config.enums.PayStatusEnum;
import cn.j3code.config.enums.PayTypeEnum;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @TableName sb_commodity_order
 */
@TableName(value = "sb_commodity_order")
@Data
public class CommodityOrder implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 商户id
     */
    private Long merchantId;

    /**
     * 商品id
     */
    private Long commodityId;

    /**
     * 订单编号
     */
    private String orderNumber;

    /**
     * 回调url
     */
    private String callbackUrl;

    /**
     * 抵消码
     */
    private String offsetCode;

    /**
     * 金额
     */
    private BigDecimal money;

    /**
     * 价格说明（优惠扣减说明等...）
     */
    private String moneyExplain;

    /**
     * 支付状态
     */
    private PayStatusEnum payStatus;

    /**
     * 支付类型（1：支付宝、2：微信）
     */
    private PayTypeEnum payType;

    /**
     * 用户是否评价过
     * true：已评价，false：未评价
     */
    @TableField("is_evaluate")
    private Boolean evaluate;

    /**
     * 过期时间
     */
    private LocalDateTime expireTime;

    /**
     * 支付二维码
     */
    private String qrCode;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 创建人
     */
    @TableField(fill = FieldFill.INSERT)
    private String creator;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 修改人
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updater;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;


    /**
     * 订单二维码是否过期，true 已过期
     *
     * @return
     */
    public Boolean isExpired() {
        return this.getExpireTime().isBefore(LocalDateTime.now());
    }

}