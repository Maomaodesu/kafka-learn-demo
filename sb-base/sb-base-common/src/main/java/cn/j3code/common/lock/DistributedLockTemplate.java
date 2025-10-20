package cn.j3code.common.lock;

import cn.j3code.common.annotation.DistributedLock;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author J3
 * @package cn.j3code.common.lock
 * @createTime 2023/7/21 - 16:09
 * @description
 */
@Slf4j
@Component
public class DistributedLockTemplate {

    /**
     * 分布式锁执行模板
     * @param key 确保唯一
     * @param templateCode
     */
    @DistributedLock(key = "template-{1}")
    public void execute(String key, TemplateCode templateCode) {
        try {
            templateCode.code();
        } catch (Exception e) {
            log.error("DistributedLockTemplate-execute-error:", e);
            throw new RuntimeException(e);
        }
    }
}
