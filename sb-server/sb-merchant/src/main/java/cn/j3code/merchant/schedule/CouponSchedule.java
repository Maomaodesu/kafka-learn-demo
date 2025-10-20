package cn.j3code.merchant.schedule;

import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.merchant.service.CouponService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author J3
 * @package cn.j3code.merchant.schedule
 * @createTime 2023/9/13 - 12:07
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class CouponSchedule {

    private final CouponService couponService;


    /**
     * 计算优惠券状态
     */
    @DistributedLock
    @Scheduled(cron = "15 0/5 * * * ?")
    public void handlerCouponStatus() {
        couponService.handlerCouponStatus();
    }
}
