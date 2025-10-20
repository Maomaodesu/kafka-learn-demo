package cn.j3code.community.po;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sb_commodity_comment
 */
@Accessors(chain = true)
@TableName(value ="sb_commodity_comment")
@Data
public class CommodityComment implements Serializable {
    /**
     * id使用雪花
     */
    @TableId(type = IdType.ASSIGN_ID)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 商户id
     */
    private Long merchantId;

    /**
     * 条目id
     */
    private Long itemId;

    /**
     * 评论用户id
     */
    private Long userId;

    /**
     * 他的父级评论id
     */
    private Long parentId;

    /**
     * 内容
     */
    private String content;

    /**
     * 是否为发布者
     */
    @TableField("is_publisher")
    private Boolean publisher;

    /**
     * 点赞数
     */
    private Integer likeCount;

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

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}