package cn.j3code.merchant.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @TableName sb_commodity
 */
@TableName(value = "sb_commodity")
@Data
public class Commodity implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 商户id
     */
    private Long merchantId;

    /**
     * 名称
     */
    @TableField("`name`")
    private String name;

    /**
     * 头图
     */
    private String headUrl;

    /**
     * 是否收费
     */
    @TableField("is_charge")
    private Boolean charge;

    /**
     * 价格收费
     */
    private BigDecimal price;

    /**
     * 类型
     */
    @TableField("`type`")
    private String type;

    /**
     * 描述
     */
    private String description;

    /**
     * 内容
     */
    private String content;

    /**
     * 浏览量
     */
    private Integer views;

    /**
     * 是否下架
     */
    @TableField("is_delist")
    private Boolean delist;

    /**
     * 是否删除
     */
    @TableField(value = "is_delete", select = false)
    @TableLogic
    private Boolean delete;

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