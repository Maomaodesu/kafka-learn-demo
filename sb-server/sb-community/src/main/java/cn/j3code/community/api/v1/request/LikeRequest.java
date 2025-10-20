package cn.j3code.community.api.v1.request;

import cn.j3code.config.enums.CommentTypeEnum;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.community.api.v1.request
 * @createTime 2023/8/9 - 12:06
 * @description
 */
@Data
public class LikeRequest {
    @NotNull(message = "条目id不为空")
    private Long itemId;
    @NotNull(message = "点赞不为空")
    private Boolean like;
    @NotNull(message = "类型不为空")
    private CommentTypeEnum type;
}
