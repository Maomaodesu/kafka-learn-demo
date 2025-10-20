package cn.j3code.community.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.api.v1.request
 * @createTime 2023/8/13 - 18:02
 * @description
 */
@Data
public class PostPageRequest extends QueryPage {

    private Long postId;

    /**
     * 该帖子之前的数据，分页情况下
     */
    private Long postIdBefore;

    /**
     * 用户id
     */
    private Long userId;
}
