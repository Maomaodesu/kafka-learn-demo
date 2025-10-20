package cn.j3code.merchant.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.merchant.api.v1.request.AliPayConfigAddRequest;
import cn.j3code.merchant.api.v1.vo.AliPayConfigVO;
import cn.j3code.merchant.service.AliPayConfigService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author J3
 * @folder 用户端/阿里支付配置-当面付
 * @package cn.j3code.merchant.api.v1.controller
 * @createTime 2023/7/18 - 9:39
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/aliPayConfig")
public class AliPayConfigController {

    private final AliPayConfigService aliPayConfigService;


    /**
     * 获取当前商户支付配置信息
     *
     * @return
     */
    @GetMapping("/info")
    public AliPayConfigVO info() {
        return aliPayConfigService.info();
    }

    /**
     * 保存或修改配置
     *
     * @param request
     */
    @PostMapping("/saveOrUpdate")
    public void saveOrUpdate(@Validated @RequestBody AliPayConfigAddRequest request) {
        aliPayConfigService.saveOrUpdate(request);
    }

}
