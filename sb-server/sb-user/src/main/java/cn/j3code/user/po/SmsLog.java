package cn.j3code.user.po;

import cn.j3code.config.enums.SuccessFailStatusEnum;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sb_sms_log
 */
@Accessors(chain = true)
@TableName(value ="sb_sms_log")
@Data
public class SmsLog implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 号码
     */
    private String phone;

    /**
     * 发送状态
     */
    private SuccessFailStatusEnum status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 发送时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}