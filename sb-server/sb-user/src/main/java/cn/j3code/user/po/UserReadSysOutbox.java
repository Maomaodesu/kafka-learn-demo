package cn.j3code.user.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 
 * @TableName sb_user_read_sys_outbox
 */
@TableName(value ="sb_user_read_sys_outbox")
@Data
public class UserReadSysOutbox implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 系统收件箱数据读取id
     */
    private Long sysOutboxId;

    /**
     * 读取的用户id
     */
    private Long userId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}