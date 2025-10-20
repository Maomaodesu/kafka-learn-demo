package cn.j3code.merchant.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.vo.feign.coupon.CouponCreateRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author J3
 * @package cn.j3code.merchant.client.feign
 * @createTime 2023/9/12 - 16:56
 * @description
 */
@FeignClient(value = ServerNameConstants.OTHER, path = "/feign/couponImage", contextId = "CouponImageFeignClient")
public interface CouponImageFeignClient {
    @PostMapping("/create")
    String create(@Validated @RequestBody CouponCreateRequest request);
}
