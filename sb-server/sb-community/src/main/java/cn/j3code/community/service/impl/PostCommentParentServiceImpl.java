package cn.j3code.community.service.impl;

import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.j3code.community.po.PostCommentParent;
import cn.j3code.community.service.PostCommentParentService;
import cn.j3code.community.mapper.PostCommentParentMapper;
import org.springframework.stereotype.Service;

/**
 *
 */
@Service
public class PostCommentParentServiceImpl extends ServiceImpl<PostCommentParentMapper, PostCommentParent>
    implements PostCommentParentService{

    @Override
    public IPage<CommentVO> oneCommentPage(CommentPageRequest request) {

        return getBaseMapper().oneCommentPage(new Page<>(request.getCurrent(), request.getSize()), request);
    }
}




