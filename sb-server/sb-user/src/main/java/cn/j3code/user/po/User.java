package cn.j3code.user.po;

import cn.hutool.crypto.digest.MD5;
import cn.j3code.config.exception.SendSmsAuthException;
import cn.j3code.config.util.SbUtil;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.experimental.Accessors;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @TableName sb_user
 */
@Accessors(chain = true)
@TableName(value = "sb_user")
@Data
public class User implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 电话
     */
    private String phone;

    private String password;

    /**
     * 头像
     */
    private String avatarUrl;

    /**
     * 昵称
     */
    private String nickName;

    /**
     *
     */
    private String openid;

    /**
     *
     */
    private String sessionKey;

    private String intro;

    private Boolean sex;

    /**
     *
     */
    private String unionid;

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

    /**
     * 设置密码，自动加密
     *
     * @param password
     * @return
     */
    public User setPassword(String password) {
        if (StringUtils.isBlank(password)) {
            return this;
            //throw new PasswordException("密码不能为空！");
        }
        this.password = MD5.create().digestHex(password);
        return this;
    }

    public User setPhone(String phone) {
        // 校验电话号码
        if (Boolean.FALSE.equals(SbUtil.checkPhone(phone))) {
            throw new SendSmsAuthException("请正确输入电话号码！");
        }
        this.phone = phone;
        return this;
    }

    /**
     * 判断当前对象密码与传入密码是否相等
     *
     * @param password
     * @return
     */
    public Boolean passwordEqual(String password) {
        if (StringUtils.isBlank(password)) {
            return Boolean.FALSE;
        }
        /**
         * 这里，进行了两次 MD5，因为存入的时候对原值 MD5 了一次，
         * 然后取出来调用 set 的时候又 MD5 了一次，所以要进行两次 MD5 进行比较
         */
        String hex = MD5.create().digestHex(password);
        String hex02 = MD5.create().digestHex(hex);
        return StringUtils.isBlank(this.password) ? Boolean.FALSE : this.password.equals(hex02);
    }

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}