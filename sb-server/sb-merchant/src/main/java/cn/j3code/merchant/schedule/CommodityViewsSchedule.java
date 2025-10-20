package cn.j3code.merchant.schedule;

import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.merchant.service.CommodityService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

/**
 * @author J3
 * @package cn.j3code.merchant.schedule
 * @createTime 2023/7/20 - 11:46
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class CommodityViewsSchedule {

    private final CommodityService commodityService;

    /**
     * 11,27,43,57 分钟行一次，商品的浏览量，在该时间内应该增加不了多少
     */
    @DistributedLock
    @Scheduled(cron = "45 11,27,43,57 * * * ? ")
    public void fillCommodityViews() {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start("同步商品浏览量");
        try {
            commodityService.fillCommodityViews();
        } catch (Exception e) {
            log.error("同步商品浏览量出错：", e);
        } finally {
            stopWatch.stop();
            log.info("同步商品浏览量执行时间：{}", stopWatch.getTotalTimeSeconds());
        }
    }
}
