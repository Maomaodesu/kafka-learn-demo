package cn.j3code.config.request;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.config.vo.feign.comment
 * @createTime 2023/8/7 - 15:56
 * @description
 */
@Data
public class AddCommodityCommentRequest {

    /**
     * 商户id
     */
    @NotNull(message = "商户id不为空")
    private Long merchantId;

    /**
     * 条目id
     */
    @NotNull(message = "条目id不为空")
    private Long itemId;

    /**
     * 评论用户id
     */
    @NotNull(message = "用户id不为空")
    private Long userId;

    /**
     * 内容
     */
    @NotBlank(message = "内容不为空")
    private String content;
}
