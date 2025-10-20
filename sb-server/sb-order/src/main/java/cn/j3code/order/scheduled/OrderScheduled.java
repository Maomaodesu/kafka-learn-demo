package cn.j3code.order.scheduled;

import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.order.service.CommodityOrderService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.order.scheduled
 * @createTime 2023/7/22 - 17:17
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class OrderScheduled {
    private final CommodityOrderService commodityOrderService;
    /**
     * 检查商品订单状态
     */
    @DistributedLock
    @Scheduled(cron = "15 6,13,19,27,33,39,44,49,54,59 * * * ?")
    public void checkCommodityOrderStatus() {
        commodityOrderService.checkCommodityOrderStatus();
    }
}
