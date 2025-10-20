package cn.j3code.community.service;

import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.request.MerchantCommodityCommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentListVO;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.api.v1.vo.CommodityCommentVO;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * @author J3
 * @package cn.j3code.community.service
 * @createTime 2023/8/7 - 16:07
 * @description
 */
public interface CommentService {
    CommentListVO page(CommentPageRequest request);

    IPage<CommodityCommentVO> commodityCommentPageByMerchantRole(MerchantCommodityCommentPageRequest request);

    void syncCommodityCommentLike();

    void syncPostCommentLike();

    IPage<CommentVO> twoPage(CommentPageRequest request);
}
