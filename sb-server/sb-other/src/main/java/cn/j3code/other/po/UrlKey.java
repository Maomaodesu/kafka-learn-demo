package cn.j3code.other.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sb_url_key
 */
@Accessors(chain = true)
@TableName(value ="sb_url_key")
@Data
public class UrlKey implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * key
     */
    @TableField("`key`")
    private String key;

    /**
     * 资源url
     */
    @TableField("`url`")
    private String url;

    /**
     * 上传用户
     */
    private Long userId;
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