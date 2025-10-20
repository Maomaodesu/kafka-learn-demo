package cn.j3code.community.mapper;

import cn.j3code.community.api.v1.request.PostPageRequest;
import cn.j3code.community.api.v1.vo.PostVO;
import cn.j3code.community.po.Post;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

/**
* @author J3code
* @description 针对表【sb_post】的数据库操作Mapper
* @createDate 2023-08-13 17:53:32
* @Entity cn.j3code.community.po.Post
*/
public interface PostMapper extends BaseMapper<Post> {

    IPage<PostVO> page(@Param("page") Page<Object> page, @Param("request") PostPageRequest request);
    IPage<PostVO> pageLikeCount(@Param("page") Page<Object> page, @Param("request") PostPageRequest request);

    Integer getUserPostLikeCount(@Param("userId") Long userId);

    Integer getPostCommentCount(@Param("postVOId") Long postVOId);
}




