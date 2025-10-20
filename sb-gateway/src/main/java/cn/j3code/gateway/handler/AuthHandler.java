package cn.j3code.gateway.handler;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.TokenAuthException;
import cn.j3code.config.util.SbUtil;
import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @author J3
 * @package cn.j3code.apgateway.util
 * @createTime 2023/2/3 - 17:10
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class AuthHandler {

    private final RedisTemplate<String, Object> redisTemplate;

    public Map<String, Object> auth(String url, String token) {
        // 根据 token，获取认证 key
        String key = SbUtil.loginRedisKey(token);

        if (url.contains(UrlPrefixConstants.ADMIN)) {
            // 管理员 key
            key = SbUtil.adminLoginRedisKey(token);
        }

        // 判断 key 是否存在
        Object obj = redisTemplate.opsForValue().get(key);
        if (Objects.isNull(obj)) {
            // 认证失败了，抛错
            throw new TokenAuthException(SysExceptionEnum.TOKEN_AUTH_ERROR.getDescription());
        }

        // 自动续约
        redisTemplate.expire(key, ServerNameConstants.AUTH_KEY_EXPIRED_TIME);
        // 返回用户信息
        return JSONObject.parseObject(obj.toString(), Map.class);
    }

    public Map<String, Object> getUserInfo(String url, String token) {
        // 根据 token，获取认证 key
        String key = SbUtil.loginRedisKey(token);

        if (url.contains(UrlPrefixConstants.ADMIN)) {
            // 管理员 key
            key = SbUtil.adminLoginRedisKey(token);
        }

        // 判断 key 是否存在
        Object obj = redisTemplate.opsForValue().get(key);
        if (Objects.isNull(obj)) {
            return new HashMap<>();
        }

        // 自动续约
        redisTemplate.expire(key, ServerNameConstants.AUTH_KEY_EXPIRED_TIME);
        // 返回用户信息
        return JSONObject.parseObject(obj.toString(), Map.class);
    }
}
