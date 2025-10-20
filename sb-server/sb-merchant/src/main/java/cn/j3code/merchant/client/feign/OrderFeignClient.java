package cn.j3code.merchant.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.request.OrderPanelRequest;
import cn.j3code.config.vo.feign.order.OrderPanelVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.client.feign
 * @createTime 2023/9/16 - 11:20
 * @description
 */
@FeignClient(value = ServerNameConstants.ORDER, path = "/feign/order", contextId = "OrderFeignClient")
public interface OrderFeignClient {

    @PostMapping("/orderPanelData")
    OrderPanelVO orderPanelData(@RequestBody OrderPanelRequest request);

}
