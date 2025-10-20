package cn.j3code.community.service;

import cn.j3code.community.api.v1.request.AddPostRequest;
import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.request.PostCommentRequest;
import cn.j3code.community.api.v1.request.PostPageRequest;
import cn.j3code.community.api.v1.vo.CommentListVO;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.api.v1.vo.PostVO;
import cn.j3code.community.api.v1.vo.UserPostStatisticsVO;
import cn.j3code.community.po.Post;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author J3code
* @description 针对表【sb_post】的数据库操作Service
* @createDate 2023-08-13 17:53:32
*/
public interface PostService extends IService<Post> {

    PostVO add(AddPostRequest request);

    IPage<PostVO> page(PostPageRequest request);

    UserPostStatisticsVO userPostStatistics();

    void syncPostLike();

    void delete(Long id);

    CommentVO comment(PostCommentRequest request);

    CommentListVO commentPage(CommentPageRequest request);

    IPage<CommentVO> towCommentPage(CommentPageRequest request);

    IPage<PostVO> mePostPage(PostPageRequest request);
}
