package cn.j3code.community.service.impl;

import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.request.MerchantCommodityCommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentListVO;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.api.v1.vo.CommodityCommentVO;
import cn.j3code.community.converter.CommentConverter;
import cn.j3code.community.mapper.CommodityCommentMapper;
import cn.j3code.community.po.CommodityComment;
import cn.j3code.community.service.CommodityCommentService;
import cn.j3code.community.service.LikeService;
import cn.j3code.config.enums.CommentTypeEnum;
import cn.j3code.config.request.AddCommodityCommentRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.stream.Collectors;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class CommodityCommentServiceImpl extends ServiceImpl<CommodityCommentMapper, CommodityComment>
        implements CommodityCommentService {

    private final CommentConverter commentConverter;
    private final LikeService likeService;

    @Override
    public void add(AddCommodityCommentRequest request) {
        save(commentConverter.converter(request));
    }

    @Override
    public CommentListVO page(CommentPageRequest request) {
        CommentListVO vo = new CommentListVO();
        // 设置评论总数
        vo.setCommentTotal(lambdaQuery()
                .eq(CommodityComment::getItemId, request.getItemId())
                .count());

        // 分页查出所有一级的评论
        IPage<CommentVO> commentPageData = getBaseMapper().page(new Page<>(request.getCurrent(), request.getSize()), request);
        vo.setCommentPageData(commentPageData);

        // 用户评论点赞状态
        Map<Long, Boolean> itemIdToLikeMap = likeService.getItemLikeState(vo.getCommentPageData().getRecords().stream().map(CommentVO::getId).collect(Collectors.toList()), CommentTypeEnum.COMMODITY);
        // redis 中评论点赞数量
        Map<Long, Integer> itemIdToLikeCountMap = likeService.getItemLikeCount(vo.getCommentPageData().getRecords().stream().map(CommentVO::getId).collect(Collectors.toList()), CommentTypeEnum.COMMODITY, Boolean.FALSE)
                .getItemLikeCount();

        // 填充评论点赞数量及当前用户点赞状态
        vo.getCommentPageData().getRecords().forEach(parentComment -> {
            parentComment.setLike(itemIdToLikeMap.get(parentComment.getId()));
            parentComment.setLikeCount(parentComment.getLikeCount() + itemIdToLikeCountMap.get(parentComment.getId()));

            // 商品评论目前不支持二级评论也就是说根本没有评论回复的功能，不过后续有个帖子功能
            // 届时会在那个功能中添加评论回复功能
            parentComment.setChildCommentPage(new Page<>());
        });

        return vo;
    }

    @Override
    public Integer getCommentCount(Long itemId) {

        return lambdaQuery()
                .eq(CommodityComment::getItemId, itemId)
                .count().intValue();
    }

    @Override
    public void delete(Long itemId, Long userId) {
        lambdaUpdate()
                .set(CommodityComment::getDelete, Boolean.TRUE)
                .eq(CommodityComment::getItemId, itemId)
                .eq(CommodityComment::getUserId, userId)
                .update();
    }

    @Override
    public IPage<CommodityCommentVO> commodityCommentPageByMerchantRole(MerchantCommodityCommentPageRequest request) {
        return getBaseMapper().commodityCommentPageByMerchantRole(
                new Page<CommodityCommentVO>(request.getCurrent(), request.getSize()),
                request);
    }
}




