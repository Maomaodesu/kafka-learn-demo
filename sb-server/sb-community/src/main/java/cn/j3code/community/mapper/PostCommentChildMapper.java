package cn.j3code.community.mapper;

import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.po.PostCommentChild;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

/**
 * @Entity cn.j3code.community.po.PostCommentChild
 */
public interface PostCommentChildMapper extends BaseMapper<PostCommentChild> {

    IPage<CommentVO> twoCommentPage(@Param("page") Page<CommentVO> page, @Param("request") CommentPageRequest request);
}




