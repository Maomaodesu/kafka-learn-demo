package cn.j3code.merchant.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.merchant.api.v1.request.UpdateMerchantRequest;
import cn.j3code.merchant.api.v1.vo.MerchantVO;
import cn.j3code.merchant.api.v1.vo.OpenMerchantMoneyVO;
import cn.j3code.merchant.api.v1.vo.OpenMerchantQrCodeVO;
import cn.j3code.merchant.service.MerchantService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * @author J3
 * @folder 用户端/商户接口
 * @package cn.j3code.merchant.api.v1.controller
 * @createTime 2023/7/3 - 16:25
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/merchant")
public class MerchantController {

    private final MerchantService service;

    /**
     * 获取登录人的商户信息
     *
     * @return 商户信息
     */
    @GetMapping("/info")
    public MerchantVO info() {
        return service.info();
    }

    /**
     * 根据id获取商户信息
     *
     * @return 商户信息
     */
    @GetMapping("/infoById")
    public MerchantVO infoById(@RequestParam("id") Long id) {
        return service.infoById(id);
    }

    /**
     * 根据商户开通年限获取开通金额
     *
     * @param year 开通年限，默认 1
     * @return 返回开通金额
     */
    @GetMapping("/openMerchantMoney")
    public OpenMerchantMoneyVO openMerchantMoney(@RequestParam(name = "year", required = false, defaultValue = "1") Integer year) {
        return service.openMerchantMoney(year);
    }

    /**
     * 获取支付二维码
     *
     * @param year 开通年限
     * @return 支付信息
     */
    @GetMapping("/getOpenMerchantQrCode")
    public OpenMerchantQrCodeVO getOpenMerchantQrCode(@RequestParam(name = "year") Integer year) {
        return service.getOpenMerchantQrCode(year);
    }

    /**
     * 开通商户支付确认
     * 这个接口触发场景是支付二维码弹出中的确认按钮，点击之后，校验一下是否支付
     * 支付则返回商户信息，表示开通成功
     * 未支付，则提示未支付
     *
     * @param orderNumber 订单编号
     * @return
     */
    @GetMapping("/verifyPay")
    public MerchantVO verifyPay(@RequestParam(name = "orderNumber") String orderNumber) {
        return service.verifyPay(orderNumber);
    }

    /**
     * 商户信息修改
     *
     * @param request 请求体
     */
    @PostMapping("/update")
    public void update(@RequestBody UpdateMerchantRequest request) {
        service.update(request);
    }
}
