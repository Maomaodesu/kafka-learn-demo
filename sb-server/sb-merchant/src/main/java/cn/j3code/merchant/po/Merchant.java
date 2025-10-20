package cn.j3code.merchant.po;

import cn.j3code.config.enums.MerchantStatusEnum;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sb_merchant
 */
@TableName(value ="sb_merchant")
@Data
public class Merchant implements Serializable {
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
     * 商户名称
     */
    private String merchantName;

    /**
     * 商户联系方式
     */
    private String phone;

    /**
     * 商户类型：商户的类型，例如餐饮、零售、服务等
     */
    private String merchantType;

    /**
     * 商户简介
     */
    private String intro;

    /**
     * 过期时间
     */
    private LocalDate expirationTime;

    /**
     * 状态（有效、过期、封禁）
     */
    private MerchantStatusEnum status;

    /**
     * 评分
     */
    private Double mark;

    /**
     * 头图
     */
    private String headViewUrl;

    /**
     * 其他（类似于扩展）
     */
    private String other;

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