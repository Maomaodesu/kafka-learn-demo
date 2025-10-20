package cn.j3code.config.util;

import cn.j3code.config.exception.SysException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.function.Consumer;

/**
 * @author J3
 * @package cn.j3code.config.util
 * @createTime 2023/7/6 - 11:06
 * @description 事务执行模板
 */
@Slf4j
public class MyTransactionTemplate {

    public static void execute(TransactionTemplate transactionTemplate, Consumer<Boolean> consumer, String errorMessage) {
        Boolean execute = transactionTemplate.execute(trStatus -> {
            try {
                // 执行业务
                consumer.accept(Boolean.TRUE);
            } catch (Exception e) {
                log.error(errorMessage, e);
                trStatus.setRollbackOnly();
                return Boolean.FALSE;
            }
            return Boolean.TRUE;
        });

        if (Boolean.FALSE.equals(execute)) {
            // 出错了
            throw new SysException(errorMessage);
        }
    }

}
