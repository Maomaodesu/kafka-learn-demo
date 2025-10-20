package cn.j3code.user.service.impl;

import cn.j3code.common.config.ParameterConfig;
import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.LoginAuthException;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.user.po.User;
import cn.j3code.user.service.AdminService;
import com.alibaba.fastjson.JSON;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.service.impl
 * @createTime 2023/7/11 - 22:07
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final ParameterConfig parameterConfig;
    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public String adminLogin(String username, String password) {
        if (Boolean.FALSE.equals(parameterConfig.getAdminInfo().getUsername().equals(username)) ||
                Boolean.FALSE.equals(parameterConfig.getAdminInfo().getPassword().equals(password))) {
            throw new LoginAuthException(SysExceptionEnum.LOGIN_ERROR.getDescription());
        }

        // 生成 token，并存入 redis（带过期时间）
        String token = SbUtil.getTokenStr();
        redisTemplate.opsForValue().set(SbUtil.adminLoginRedisKey(token), JSON.toJSONString(new User()), ServerNameConstants.AUTH_KEY_EXPIRED_TIME);

        // 返回 token
        return token;
    }

    @Override
    public void logOut() {
        String loginRedisKey = SbUtil.adminLoginRedisKey(SecurityUtil.getToken());
        if (Boolean.TRUE.equals(redisTemplate.hasKey(loginRedisKey))) {
            redisTemplate.delete(loginRedisKey);
        }
    }
}
