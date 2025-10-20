package cn.j3code.user.po;

import cn.j3code.config.enums.UserCenterMessageTypeEnum;
import cn.j3code.config.enums.UserCenterServiceMessageTypeEnum;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sb_user_inbox
 */
@TableName(value ="sb_user_inbox")
@Data
public class UserInbox implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 消息数据唯一id
     */
    private String uuid;

    /**
     * 消息类型
     */
    private UserCenterMessageTypeEnum messageType;

    /**
     * 业务数据id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long itemId;

    /**
     * 冗余一个帖子id进来
     */
    private Long postId;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 业务数据类型
     */
    private UserCenterServiceMessageTypeEnum serviceMessageType;

    /**
     * 发起方的用户ID
     */
    private Long fromUserId;

    /**
     * 接收方的用户ID
     */
    private Long toUserId;

    /**
     * 用户最新读取位置ID
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long readPositionId;

    /**
     * 
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}