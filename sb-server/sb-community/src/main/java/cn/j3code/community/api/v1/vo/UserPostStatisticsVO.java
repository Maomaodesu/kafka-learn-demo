package cn.j3code.community.api.v1.vo;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author J3
 * @package cn.j3code.community.api.v1.vo
 * @createTime 2023/8/14 - 15:52
 * @description
 */
@Data
@Accessors(chain = true)
public class UserPostStatisticsVO {
    /**
     * 用户帖子数量
     */
    private Integer postCount;
    /**
     * 用户帖子点赞数量（统计有5 分钟左右滞后）
     */
    private Integer postLikeCount;
}
