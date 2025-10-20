package cn.j3code.common.aop;

import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.util.SecurityUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * @author J3
 * @package cn.j3code.common.aop
 * @createTime 2023/8/3 - 10:26
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
@Aspect
public class MerchantRoleAspect {
    @Pointcut("@annotation(cn.j3code.common.annotation.MerchantRole)")
    public void merchantRole() {
    }

    @Before("merchantRole()")
    public void before(JoinPoint joinPoint) {
        Integer value = SecurityUtil.getMerchant();
        if (value == 1){
            return;
        }
        throw new SysException(SysExceptionEnum.NOT_OPEN_MERCHANT_ERROR);
    }
}
