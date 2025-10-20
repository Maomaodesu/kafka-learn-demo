package cn.j3code.other.service;

import cn.j3code.config.vo.feign.coupon.CouponCreateRequest;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author J3
 * @package cn.j3code.other.service
 * @createTime 2023/7/14 - 17:08
 * @description
 */
public interface FileService {
    String imageUpload(MultipartFile file);

    String couponImageCreate(CouponCreateRequest request);
}
