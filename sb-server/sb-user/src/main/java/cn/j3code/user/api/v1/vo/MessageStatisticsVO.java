package cn.j3code.user.api.v1.vo;

import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.user.api.v1.vo
 * @createTime 2023/8/24 - 14:26
 * @description
 */
@Data
public class MessageStatisticsVO {
    /**
     * 未读点赞数
     */
    private Integer likeCount = 0;

    /**
     * 未读评论数
     */
    private Integer commentCount = 0;

    /**
     * 系统消息数
     */
    private Integer sysCount = 0;

    private Integer followCount = 0;

    /**
     * 上面三者之和
     */
    private Integer total = 0;
}
