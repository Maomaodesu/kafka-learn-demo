package cn.j3code.merchant.api.feign;

import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.request.CheckCouponRequest;
import cn.j3code.config.request.UpdateOffsetCodeStatusRequest;
import cn.j3code.config.vo.feign.coupon.CheckCouponVO;
import cn.j3code.merchant.service.CouponLogService;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @package cn.j3code.merchant.api.feign
 * @createTime 2023/9/15 - 10:40
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/coupon")
@AllArgsConstructor
public class CouponFeignApi {

    private final CouponLogService couponLogService;

    /**
     * 检查优惠券抵消码
     *
     * @param request
     * @return
     */
    @PostMapping("/checkCouponOffsetCode")
    public CheckCouponVO checkCouponOffsetCode(@Validated @RequestBody CheckCouponRequest request) {
        return couponLogService.checkCouponOffsetCode(request);
    }

    /**
     * 修改抵消码状态
     *
     * @param request
     */
    @PostMapping("/updateOffsetCodeStatus")
    public void updateOffsetCodeStatus(@Validated @RequestBody UpdateOffsetCodeStatusRequest request) {
        couponLogService.updateOffsetCodeStatus(request);
    }
}
