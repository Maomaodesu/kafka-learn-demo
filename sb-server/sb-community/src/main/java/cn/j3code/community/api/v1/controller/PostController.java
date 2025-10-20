package cn.j3code.community.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.community.api.v1.request.AddPostRequest;
import cn.j3code.community.api.v1.request.PostCommentRequest;
import cn.j3code.community.api.v1.request.PostPageRequest;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.api.v1.vo.PostVO;
import cn.j3code.community.api.v1.vo.UserPostStatisticsVO;
import cn.j3code.community.service.PostService;
import cn.j3code.config.constant.UrlPrefixConstants;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @folder 用户端/帖子接口
 * @package cn.j3code.community.api.v1.controller
 * @createTime 2023/8/13 - 17:55
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/post")
public class PostController {

    private final PostService postService;

    /**
     * 发表帖子
     *
     * @param request
     */
    @PostMapping("/add")
    public PostVO add(@Validated @RequestBody AddPostRequest request) {
        return postService.add(request);
    }


    /**
     * 帖子分页数据
     *
     * @param request
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<PostVO>}
     * @return
     */
    @GetMapping("/page")
    public IPage<PostVO> page(PostPageRequest request) {
        return postService.page(request);
    }

    /**
     * 用户帖子信息统计
     *
     * @return
     */
    @GetMapping("/userPostStatistics")
    public UserPostStatisticsVO userPostStatistics() {
        return postService.userPostStatistics();
    }

    /**
     * 帖子删除
     *
     * @param id
     */
    @GetMapping("/delete")
    public void delete(@RequestParam("id") Long id) {
        postService.delete(id);
    }


    /**
     * 帖子评论
     *
     * @param request
     */
    @PostMapping("/comment")
    public CommentVO comment(@Validated @RequestBody PostCommentRequest request) {
        return postService.comment(request);
    }

    /**
     * 我的帖子列表
     *
     * @param request
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<PostVO>}
     * @return
     */
    @GetMapping("/mePostPage")
    public IPage<PostVO> mePostPage(PostPageRequest request) {
        return postService.mePostPage(request);
    }
}
