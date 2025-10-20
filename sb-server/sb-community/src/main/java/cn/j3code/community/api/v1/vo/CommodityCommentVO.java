package cn.j3code.community.api.v1.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/8/10 - 18:11
 * @description
 */
@Data
public class CommodityCommentVO {
    /**
     * 商品id
     */
    private Long commodityId;

    /**
     * 商品名称
     */
    private String commodityName;

    /**
     * 用户id
     */
    private Long userId;
    /**
     * 用户昵称
     */
    private String nickName;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 评论点赞数（有6-10分钟滞后）
     */
    private Integer likeCount;

    /**
     * 评论时间
     */
    private LocalDateTime createTime;

    /**
     * 是否删除
     * 这个删除是指评价被用户删除了
     */
    private Boolean delete;
}
