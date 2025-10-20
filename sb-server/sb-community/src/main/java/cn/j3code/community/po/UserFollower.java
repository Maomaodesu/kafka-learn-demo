package cn.j3code.community.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @TableName sb_user_follower
 */
@TableName(value = "sb_user_follower")
@Data
public class UserFollower implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 粉丝id
     */
    private Long followerId;

    /**
     * 状态，false未关注，true关注
     */
    @TableField("`status`")
    private Boolean status;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}