package cn.j3code.community.service.impl;

import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.j3code.community.po.PostCommentChild;
import cn.j3code.community.service.PostCommentChildService;
import cn.j3code.community.mapper.PostCommentChildMapper;
import org.springframework.stereotype.Service;

/**
 *
 */
@Service
public class PostCommentChildServiceImpl extends ServiceImpl<PostCommentChildMapper, PostCommentChild>
    implements PostCommentChildService{

    @Override
    public IPage<CommentVO> twoCommentPage(CommentPageRequest request) {
        return getBaseMapper().twoCommentPage(new Page<>(request.getCurrent(), request.getSize()), request);
    }
}




