package cn.j3code.other.schedule;

import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.other.service.IpBlackListService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author J3
 * @package cn.j3code.other.schedule
 * @createTime 2023/7/11 - 15:43
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class IpBlackListSchedule {

    private final IpBlackListService ipBlackListService;


    @DistributedLock
    @Scheduled(cron = "0 0/5 * * * ?")
    public void checkIpBlackList(){
        ipBlackListService.checkIpBlackList();
    }
}
