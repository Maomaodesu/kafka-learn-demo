package cn.j3code.community.converter;

import cn.j3code.community.api.v1.request.PostCommentRequest;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.po.CommodityComment;
import cn.j3code.community.po.PostCommentChild;
import cn.j3code.community.po.PostCommentParent;
import cn.j3code.config.request.AddCommodityCommentRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * @author J3
 * @package cn.j3code.community.converter
 * @createTime 2023/8/7 - 16:48
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface CommentConverter {
    CommentVO converter(CommodityComment commodityComment);

    CommodityComment converter(AddCommodityCommentRequest request);

    @Mapping(source = "postId", target = "itemId")
    PostCommentChild converter(PostCommentRequest request);

    @Mapping(source = "postId", target = "itemId")
    PostCommentParent converterToOne(PostCommentRequest request);

    CommentVO converter(PostCommentChild commentChild);

    CommentVO converter(PostCommentParent commentParent);
}
