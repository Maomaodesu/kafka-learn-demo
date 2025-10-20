package cn.j3code.community.api.v1.vo;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author J3
 * @package cn.j3code.community.api.v1.vo
 * @createTime 2023/8/7 - 16:38
 * @description
 */
@Data
@Accessors(chain = true)
public class CommentListVO {
    /**
     * 评论分页数据
     */
    private IPage<CommentVO> commentPageData;

    /**
     * 评论总数
     */
    private Long commentTotal;
}
