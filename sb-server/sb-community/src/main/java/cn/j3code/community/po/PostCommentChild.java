package cn.j3code.community.po;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sb_post_comment_child
 */
@TableName(value ="sb_post_comment_child")
@Data
public class PostCommentChild implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.ASSIGN_ID)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 条目id
     */
    private Long itemId;

    /**
     * 父评论id，也即第一级评论
     */
    private Long parentId;

    /**
     * 被回复的评论id（没有则是回复父级评论，有则是回复这个人的评论）
     */
    private Long replyId;

    /**
     * 评论人id
     */
    private Long userId;

    /**
     * 内容
     */
    private String content;

    /**
     * 点赞数
     */
    private Integer likeCount;

    /**
     * 是否为发布者
     */
    @TableField(value = "is_publisher")
    private Boolean publisher;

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