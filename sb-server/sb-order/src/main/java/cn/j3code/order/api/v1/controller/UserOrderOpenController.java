package cn.j3code.order.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.order.service.CommodityOrderService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.order.api.v1.controller
 * @createTime 2023/7/22 - 17:18
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.OPEN + "/userOrder")
public class UserOrderOpenController {
    private final CommodityOrderService commodityOrderService;
    /**
     * 购买商品支付成功回调
     * 给支付宝调用的
     *
     * @param request
     * @param response
     */
    @PostMapping("/buyCommoditySuccess")
    public void buyCommoditySuccess(HttpServletRequest request, HttpServletResponse response) {
        commodityOrderService.buyCommoditySuccess(request, response);
    }
}
