package cn.j3code.community.service;

import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.request.MerchantCommodityCommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentListVO;
import cn.j3code.community.api.v1.vo.CommodityCommentVO;
import cn.j3code.community.po.CommodityComment;
import cn.j3code.config.request.AddCommodityCommentRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface CommodityCommentService extends IService<CommodityComment> {

    void add(AddCommodityCommentRequest request);

    CommentListVO page(CommentPageRequest request);

    Integer getCommentCount(Long itemId);

    void delete(Long itemId, Long userId);

    IPage<CommodityCommentVO> commodityCommentPageByMerchantRole(MerchantCommodityCommentPageRequest request);
}
