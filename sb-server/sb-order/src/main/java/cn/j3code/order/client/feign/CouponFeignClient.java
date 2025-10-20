package cn.j3code.order.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.request.CheckCouponRequest;
import cn.j3code.config.request.UpdateOffsetCodeStatusRequest;
import cn.j3code.config.vo.feign.coupon.CheckCouponVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author J3
 * @package cn.j3code.order.client.feign
 * @createTime 2023/9/15 - 11:33
 * @description
 */
@FeignClient(value = ServerNameConstants.MERCHANT, path = "/feign/coupon", contextId = "CouponFeignClient")
public interface CouponFeignClient {
    /**
     * 核验抵消码
     *
     * @param request
     * @return
     */
    @PostMapping("/checkCouponOffsetCode")
    CheckCouponVO checkCouponOffsetCode(@Validated @RequestBody CheckCouponRequest request);


    /**
     * 修改抵消码状态
     *
     * @param request
     */
    @PostMapping("/updateOffsetCodeStatus")
    void updateOffsetCodeStatus(@Validated @RequestBody UpdateOffsetCodeStatusRequest request);
}
