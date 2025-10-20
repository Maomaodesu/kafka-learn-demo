package cn.j3code.order.api.feign;

import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.request.OrderPanelRequest;
import cn.j3code.config.vo.feign.order.OrderPanelVO;
import cn.j3code.order.service.CommodityOrderService;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.order.api.feign
 * @createTime 2023/9/16 - 11:22
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/order")
@AllArgsConstructor
public class OrderFeignApi {

    private final CommodityOrderService commodityOrderService;

    @PostMapping("/orderPanelData")
    public OrderPanelVO orderPanelData(@Validated @RequestBody OrderPanelRequest request) {
        return commodityOrderService.orderPanelData(request);
    }
}
