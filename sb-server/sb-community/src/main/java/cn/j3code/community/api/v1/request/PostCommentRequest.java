package cn.j3code.community.api.v1.request;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.community.api.v1.request
 * @createTime 2023/8/15 - 11:14
 * @description
 */
@Data
public class PostCommentRequest {
    /**
     * 帖子id
     */
    @NotNull(message = "帖子id不为空")
    private Long postId;
    /**
     * 回复id，如：a 回复 b 的评论，那么回复id 就是 b 的评论id
     */
    private Long replyId;

    /**
     * 父级评论id
     */
    private Long parentId;

    /**
     * 内容
     */
    @NotNull(message = "评论内容不为空")
    private String content;
}
