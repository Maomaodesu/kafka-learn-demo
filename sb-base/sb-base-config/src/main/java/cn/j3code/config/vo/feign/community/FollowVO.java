package cn.j3code.config.vo.feign.community;

import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.config.vo.feign.community
 * @createTime 2023/9/4 - 10:17
 * @description
 */
@Data
public class FollowVO {

    /**
     * 用户的关注数
     */
    private Long followCount;

    /**
     * 用户的粉丝数
     */
    private Long followerCount;

    /**
     * 登录人是否关注该用户
     */
    private Boolean follow;
}
