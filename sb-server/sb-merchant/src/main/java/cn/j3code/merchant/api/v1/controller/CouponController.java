package cn.j3code.merchant.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.merchant.api.v1.request.CouponAddRequest;
import cn.j3code.merchant.api.v1.request.CouponPageQuery;
import cn.j3code.merchant.api.v1.request.CouponUpdateRequest;
import cn.j3code.merchant.api.v1.vo.CouponInfoVO;
import cn.j3code.merchant.service.CouponService;
import cn.j3code.merchant.util.MerchantSecurityUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

/**
 * @author J3
 * @folder 用户端/优惠券管理
 * @package cn.j3code.merchant.api.v1.controller
 * @createTime 2023/9/12 - 16:15
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/coupon")
public class CouponController {

    private final CouponService couponService;

    /**
     * 分页查询
     *
     * @param query
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<CouponInfoVO>}
     * @return
     */
    @GetMapping("/couponPage")
    public IPage<CouponInfoVO> couponPage(CouponPageQuery query) {
        // 只查找对应商户数据
        query.setMerchantId(Objects.requireNonNull(MerchantSecurityUtil.getMerchantId(), "数据出错！"));
        return couponService.couponPage(query);
    }

    /**
     * 创建优惠券
     *
     * @param request
     */
    @PostMapping("/create")
    public void create(@Validated @RequestBody CouponAddRequest request) {
        couponService.create(request);
    }

    @PostMapping("/update")
    public void update(@Validated @RequestBody CouponUpdateRequest request) {
        couponService.update(request);
    }

    /**
     * 生成优惠券图片
     *
     * @param id 优惠券 id
     * @return
     */
    @GetMapping("/createImage")
    public String createImage(@RequestParam("id") Long id) {
        return couponService.createImage(id);
    }

    /**
     * 优惠券信息
     *
     * @param id
     * @return
     */
    @GetMapping("/infoById")
    public CouponInfoVO infoById(@RequestParam("id") Long id) {
        return couponService.infoById(id);
    }

    /**
     * 启停优惠券
     *
     * @param id
     * @param stop
     */
    @GetMapping("/stopCoupon")
    public void stopCoupon(@RequestParam("id") Long id, @RequestParam("stop") Boolean stop) {
        couponService.stopCoupon(id, stop);
    }
}
