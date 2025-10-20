package cn.j3code.gateway.handler;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.util.IpUtil;
import cn.j3code.config.util.SbUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

/**
 * @author J3
 * @package cn.j3code.gateway.handler
 * @createTime 2023/7/10 - 17:12
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class IpBlackListHandler {

    private final RedisTemplate<String, Object> redisTemplate;

    public Boolean checkIp(ServerHttpRequest request) {
        try {
            String ip = IpUtil.getClientIpServerHttp(request);
            log.info("用户请求IP：{}", ip);

            // 忽略局域网 ip 记录
            for (String localIp : ServerNameConstants.LOCAL_IPS) {
                if (ip.contains(localIp)) {
                    // 局域网地址，不记录
                    return Boolean.FALSE;
                }
            }
            return redisTemplate.opsForSet().isMember(SbUtil.getIpBlacklistKey(), ip);
        } catch (Exception e) {
            // 错误处理
            log.error("获取用户请求IP失败：", e);
            return Boolean.FALSE;
        }
    }
}
