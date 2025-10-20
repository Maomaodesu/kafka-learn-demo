package cn.j3code.community.api.v1.request;

import cn.j3code.config.enums.CommentTypeEnum;
import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.community.api.v1.request
 * @createTime 2023/8/7 - 16:11
 * @description
 */
@Data
public class CommentPageRequest extends QueryPage {

    /**
     * 评论条目id
     */
    @NotNull(message = "评论条目id不为空")
    private Long itemId;

    /**
     * 该条目之前的数据，分页情况下
     */
    private Long itemIdBefore;

    /**
     * 评论类型
     */
    @NotNull(message = "评论类型不为空")
    private CommentTypeEnum type;

    /**
     * 评论的父级评论id
     */
    private Long parentId;
}
