package cn.j3code.merchant.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.merchant.service.MerchantService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.controller
 * @createTime 2023/7/5 - 16:30
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.OPEN + "/merchant")
public class MerchantOpenController {

    private final MerchantService merchantService;

    /**
     * 开通商户支付成功回调
     * 给支付宝调用的
     *
     * @param request
     * @param response
     */
    @PostMapping("/openMerchantSuccess")
    public void openMerchantSuccess(HttpServletRequest request, HttpServletResponse response) {
        merchantService.openMerchantSuccess(request, response);
    }
}
