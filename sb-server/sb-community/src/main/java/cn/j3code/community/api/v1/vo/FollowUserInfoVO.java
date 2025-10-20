package cn.j3code.community.api.v1.vo;

import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.community.api.v1.vo
 * @createTime 2023/9/4 - 14:38
 * @description
 */
@Data
public class FollowUserInfoVO {

    private Long userId;

    /**
     * 头像
     */
    private String avatarUrl;

    /**
     * 昵称
     */
    private String nickName;
}
