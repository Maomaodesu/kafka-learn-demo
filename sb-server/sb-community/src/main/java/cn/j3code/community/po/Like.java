package cn.j3code.community.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sb_like
 */
@TableName(value ="sb_like")
@Data
public class Like implements Serializable {
    /**
     * id使用雪花
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 点赞条目id
     */
    private Long itemId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 是否点赞，true点赞，false未点赞
     */
    @TableField("`like`")
    private Boolean like;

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