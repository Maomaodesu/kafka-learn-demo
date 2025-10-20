package cn.j3code.community.service;

import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.po.PostCommentChild;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface PostCommentChildService extends IService<PostCommentChild> {

    IPage<CommentVO> twoCommentPage(CommentPageRequest request);
}
