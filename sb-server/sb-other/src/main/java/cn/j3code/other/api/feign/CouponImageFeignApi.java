package cn.j3code.other.api.feign;

import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.vo.feign.coupon.CouponCreateRequest;
import cn.j3code.other.service.FileService;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @package cn.j3code.other.api.feign
 * @createTime 2023/9/12 - 16:48
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/couponImage")
@AllArgsConstructor
public class CouponImageFeignApi {

    private final FileService fileService;

    @PostMapping("/create")
    public String create(@Validated @RequestBody CouponCreateRequest request) {
        return fileService.couponImageCreate(request);
    }

}
