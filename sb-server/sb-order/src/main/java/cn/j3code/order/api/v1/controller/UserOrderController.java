package cn.j3code.order.api.v1.controller;

import cn.j3code.common.annotation.MerchantRole;
import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.order.api.v1.request.OrderEvaluateRequest;
import cn.j3code.order.api.v1.request.OrderPageQuery;
import cn.j3code.order.api.v1.vo.BuyCommodityInfoVO;
import cn.j3code.order.api.v1.vo.MerchantOrderVO;
import cn.j3code.order.api.v1.vo.UserOrderVO;
import cn.j3code.order.service.CommodityOrderService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @folder 用户端/订单相关接口
 * @package cn.j3code.order.api.v1.controller
 * @createTime 2023/7/22 - 16:15
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/userOrder")
public class UserOrderController {

    private final CommodityOrderService commodityOrderService;

    /**
     * 购买商品
     *
     * @param commodityId 商品id
     * @param offsetCode  抵消码(选填)
     * @return 购买信息
     */
    @GetMapping("/buyCommodity")
    public BuyCommodityInfoVO buyCommodity(
            @RequestParam("commodityId") Long commodityId,
            @RequestParam(value = "offsetCode", required = false) String offsetCode
    ) {
        return commodityOrderService.buyCommodity(commodityId, offsetCode);
    }

    /**
     * 验证支付
     * 用户点击确认支付按钮，调用这个功能
     *
     * @param orderNumber 订单号
     * @return 支付成功的商品内容
     */
    @GetMapping("/verifyPay")
    public String verifyPay(@RequestParam(name = "orderNumber") String orderNumber) {
        return commodityOrderService.verifyPay(orderNumber);
    }


    /**
     * 用户订单列表
     *
     * @param query
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<UserOrderVO>}
     * @return
     */
    @GetMapping("/userOrderPage")
    public IPage<UserOrderVO> userOrderPage(OrderPageQuery query) {
        return commodityOrderService.userOrderPage(query);
    }

    /**
     * 订单评价
     * 评价信息会出现在商品评论中
     *
     * @param request
     */
    @PostMapping("/orderEvaluate")
    public void orderEvaluate(@Validated @RequestBody OrderEvaluateRequest request) {
        commodityOrderService.orderEvaluate(request);
    }

    /**
     * 删除订单评价
     *
     * @param orderId
     */
    @GetMapping("/deleteOrderEvaluate")
    public void deleteOrderEvaluate(@RequestParam("orderId") Long orderId) {
        commodityOrderService.deleteOrderEvaluate(orderId);
    }

    /**
     * 商户订单列表
     *
     * @param query
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<MerchantOrderVO>}
     * @return
     * @MerchantRole 该注解，表明该接口需要商户角色访问
     */
    @MerchantRole
    @GetMapping("/merchantOrderPage")
    public IPage<MerchantOrderVO> merchantOrderPage(OrderPageQuery query) {
        return commodityOrderService.merchantOrderPage(query);
    }
}
