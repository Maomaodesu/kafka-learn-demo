package cn.j3code.config.vo.feign.user;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.config.vo.feign
 * @createTime 2023/2/5 - 0:12
 * @description
 */
@Data
@Accessors(chain = true)
public class UserVO {
    private Long id;

    /**
     * 电话
     */
    private String phone;

    /**
     * 头像
     */
    private String avatarUrl;

    /**
     * 昵称
     */
    private String nickName;

    /**
     * 是否为商户,1 是，0 不是
     */
    private Integer merchant;
    private Long merchantId;
}
