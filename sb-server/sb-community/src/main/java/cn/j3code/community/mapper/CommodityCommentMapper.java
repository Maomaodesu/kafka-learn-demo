package cn.j3code.community.mapper;

import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.request.MerchantCommodityCommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.api.v1.vo.CommodityCommentVO;
import cn.j3code.community.po.CommodityComment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

/**
 * @Entity cn.j3code.community.po.CommodityComment
 */
public interface CommodityCommentMapper extends BaseMapper<CommodityComment> {

    IPage<CommodityCommentVO> commodityCommentPageByMerchantRole(@Param("page") Page<CommodityCommentVO> page, @Param("query") MerchantCommodityCommentPageRequest request);

    IPage<CommentVO> page(@Param("page") Page<CommentVO> page, @Param("request") CommentPageRequest request);
}




