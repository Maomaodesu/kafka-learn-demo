package cn.j3code.community.api.v1.controller;

import cn.j3code.common.annotation.MerchantRole;
import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.community.api.v1.request.CommentPageRequest;
import cn.j3code.community.api.v1.request.MerchantCommodityCommentPageRequest;
import cn.j3code.community.api.v1.vo.CommentListVO;
import cn.j3code.community.api.v1.vo.CommentVO;
import cn.j3code.community.api.v1.vo.CommodityCommentVO;
import cn.j3code.community.service.CommentService;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.util.SecurityUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

/**
 * @author J3
 * @folder 用户端/评论相关接口
 * @package cn.j3code.community.api.v1.controller
 * @createTime 2023/8/7 - 15:48
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/comment")
public class CommentController {

    private final CommentService commentService;


    /**
     * 获取评论列表(分页)
     *
     * @param request
     * @return
     */
    @PostMapping("/page")
    public CommentListVO page(@Validated @RequestBody CommentPageRequest request) {
        return commentService.page(request);
    }

    /**
     * 二级评论分页列表
     *
     * @param request
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<CommentVO>}
     * @return
     */
    @PostMapping("/twoPage")
    public IPage<CommentVO> twoPage(@Validated @RequestBody CommentPageRequest request) {
        return commentService.twoPage(request);
    }

    /**
     * 商品评论分页数据-商户角色
     *
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<CommodityCommentVO>}
     * @return
     */
    @GetMapping("/commodityCommentPageByMerchantRole")
    @MerchantRole
    public IPage<CommodityCommentVO> commodityCommentPageByMerchantRole(MerchantCommodityCommentPageRequest request) {
        request.setMerchantId(Objects.requireNonNull(SecurityUtil.getMerchantId(), "获取商户信息失败！"));
        return commentService.commodityCommentPageByMerchantRole(request);
    }
}
