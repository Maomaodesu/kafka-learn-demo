package cn.j3code.merchant.schedule;

import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.merchant.service.MerchantService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.schedule
 * @createTime 2023/7/22 - 10:59
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class MerchantOpenOrderScheduled {
    private final MerchantService merchantService;

    /**
     * 检查开通商户订单状态
     */
    @DistributedLock
    @Scheduled(cron = "51 6,13,19,27,33,39,44,49,54,59 * * * ?")
    public void checkOpenMerchantOrderStatus() {
        merchantService.checkOpenMerchantOrderStatus();
    }
}
