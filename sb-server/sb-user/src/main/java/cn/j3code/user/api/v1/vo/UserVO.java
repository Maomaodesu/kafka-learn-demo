package cn.j3code.user.api.v1.vo;

import cn.j3code.config.vo.feign.community.FollowVO;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.api.v1.vo
 * @createTime 2023/7/2 - 11:38
 * @description
 */
@Accessors(chain = true)
@Data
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
     * 简介
     */
    private String intro;

    /**
     * true 男,false 女
     */
    private Boolean sex;

    /**
     *
     */
    private String openid;

    /**
     *
     */
    private LocalDateTime createTime;

    /**
     * 关注信息
     */
    private FollowVO followInfo;
}
