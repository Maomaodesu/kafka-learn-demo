package cn.j3code.community.api.v1.vo;

import cn.j3code.community.po.Post;
import lombok.Data;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.api.v1.vo
 * @createTime 2023/8/13 - 18:00
 * @description
 */
@Data
public class PostVO extends Post {
    /**
     * 头像
     */
    private String avatarUrl;

    /**
     * 昵称
     */
    private String nickName;
    /**
     * 评论数
     */
    private Integer commentCount = 0;
    /**
     * 用户点赞状态
     */
    private Boolean like;

    /**
     * 这是一个冗余字段(是否回复)，给前端用的，默认 false
     */
    private Boolean reply = Boolean.FALSE;

    /**
     * 这是一个冗余字段(回复内容)，给前端用的，
     */
    private String replyContent;
}
