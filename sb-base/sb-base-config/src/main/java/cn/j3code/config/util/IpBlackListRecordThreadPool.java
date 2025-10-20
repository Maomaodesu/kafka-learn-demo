package cn.j3code.config.util;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.*;

/**
 * @author J3
 * @package cn.j3code.other.util
 * @createTime 2023/7/11 - 15:04
 * @description 自定义线程池，准们用来记录ip黑名单的
 */
@Slf4j
public class IpBlackListRecordThreadPool {
    private static Integer corePoolSize;
    private static Integer maximumPoolSize;
    private static Integer keepAliveTime;
    private static TimeUnit unit;
    private static BlockingQueue workQueue;
    private static ThreadFactory threadFactory;
    private static RejectedExecutionHandler rejectedExecutionHandler;

    private static final ThreadPoolExecutor myThreadPool;

    static {
        corePoolSize = Runtime.getRuntime().availableProcessors();
        maximumPoolSize = corePoolSize * 2;
        keepAliveTime = 2;
        unit = TimeUnit.MINUTES;
        workQueue = new LinkedBlockingQueue(corePoolSize * 10);
        threadFactory = new ThreadFactoryBuilder().setNameFormat("ipBlackListRecord-execute-util-").build();
        rejectedExecutionHandler = new ThreadPoolExecutor.CallerRunsPolicy();
        myThreadPool = new ThreadPoolExecutor(
                corePoolSize,
                maximumPoolSize,
                keepAliveTime,
                unit,
                workQueue,
                threadFactory,
                rejectedExecutionHandler
        );
    }

    public static void execute(Runnable command) {
        try {
            myThreadPool.execute(command);
        } catch (Exception e) {
            log.error("ipBlackListRecord_execute_error:", e);
        }

    }
}
