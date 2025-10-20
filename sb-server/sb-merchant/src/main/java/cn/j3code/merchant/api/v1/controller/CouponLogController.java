package cn.j3code.merchant.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.merchant.api.v1.request.CouponLogPageQuery;
import cn.j3code.merchant.api.v1.request.MeCouponLogPageQuery;
import cn.j3code.merchant.api.v1.vo.CouponLogVO;
import cn.j3code.merchant.service.CouponLogService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author J3
 * @folder 用户端/优惠券领取管理
 * @package cn.j3code.merchant.api.v1.controller
 * @createTime 2023/9/13 - 14:21
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/couponLog")
public class CouponLogController {

    private final CouponLogService couponLogService;

    /**
     * 分页列表
     *
     * @param query
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<CouponLogVO>}
     * @return
     */
    @PostMapping("/page")
    public IPage<CouponLogVO> page(@Validated @RequestBody CouponLogPageQuery query) {
        return couponLogService.page(query);
    }

    /**
     * 分页-我的优惠券
     *
     * @param query
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<mePage>}
     * @return
     */
    @PostMapping("/mePage")
    public IPage<CouponLogVO> mePage(@RequestBody MeCouponLogPageQuery query) {
        query.setUserId(SecurityUtil.getUserId());
        return couponLogService.mePage(query);
    }

    /**
     * 领取优惠券
     *
     * @param couponId 优惠券id
     */
    @GetMapping("/create")
    public void create(@RequestParam("couponId") Long couponId) {
        couponLogService.create(couponId);
    }
}
