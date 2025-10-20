package cn.j3code.community.converter;

import cn.j3code.community.api.v1.request.AddPostRequest;
import cn.j3code.community.api.v1.vo.PostVO;
import cn.j3code.community.po.Post;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.converter
 * @createTime 2023/8/13 - 18:05
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface PostConverter {
    Post converter(AddPostRequest request);

    PostVO converter(Post request);
}
