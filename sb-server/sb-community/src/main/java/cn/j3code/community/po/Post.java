package cn.j3code.community.po;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sb_post
 */
@TableName(value ="sb_post", autoResultMap = true)
@Data
public class Post implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.ASSIGN_ID)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 内容
     */
    private String content;

    /**
     * 图片列表
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private String[] imgUrlList;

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