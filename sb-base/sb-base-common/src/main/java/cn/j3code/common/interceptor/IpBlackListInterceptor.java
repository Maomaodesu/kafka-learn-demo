package cn.j3code.common.interceptor;

import cn.j3code.common.client.feign.IpBlackListFeignClient;
import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.util.IpBlackListRecordThreadPool;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @author J3（about：https://j3code.cn）
 * @package cn.j3code.common.interceptor
 * @createTime 2022/11/30 - 23:13
 * @description
 */
@Slf4j
@Component
public class IpBlackListInterceptor implements HandlerInterceptor {

    @Autowired
    private ApplicationContext applicationContext;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String ip = request.getHeader("ip");

        if (StringUtils.isBlank(ip)){
            return HandlerInterceptor.super.preHandle(request, response, handler);
        }

        for (String localIp : ServerNameConstants.LOCAL_IPS) {
            if (ip.contains(localIp)) {
                // 局域网地址，不记录
                return HandlerInterceptor.super.preHandle(request, response, handler);
            }
        }

        /**
         * 这里使用线程池执行逻辑，因为每个请求都会走这个逻辑，
         * 所以为了不影响主流程，这里使用异步
         */
        IpBlackListRecordThreadPool.execute(() -> {
            // 记录 ip
            applicationContext.getBean(IpBlackListFeignClient.class).recordIp(ip);
        });
        return HandlerInterceptor.super.preHandle(request, response, handler);
    }
}
