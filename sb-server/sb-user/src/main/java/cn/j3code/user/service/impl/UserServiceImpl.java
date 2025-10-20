package cn.j3code.user.service.impl;

import cn.hutool.core.util.DesensitizedUtil;
import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.GlobalFeignException;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.user.api.v1.request.UpdateUserRequest;
import cn.j3code.user.api.v1.vo.UserVO;
import cn.j3code.user.client.feign.FollowFeignClient;
import cn.j3code.user.converter.UserConverter;
import cn.j3code.user.mapper.UserMapper;
import cn.j3code.user.po.User;
import cn.j3code.user.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * @author J3code
 * @description 针对表【sb_user】的数据库操作Service实现
 * @createDate 2023-06-11 15:01:39
 */
@Slf4j
@AllArgsConstructor
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
        implements UserService {

    private final UserConverter userConverter;
    private final RedisTemplate<String, Object> redisTemplate;
    private final FollowFeignClient followFeignClient;

    @Override
    public UserVO info() {
        if (Objects.isNull(SecurityUtil.getUserId())) {
            return new UserVO();
        }
        User user = Objects.requireNonNull(getById(SecurityUtil.getUserId()), SysExceptionEnum.NOT_DATA_ERROR.getDescription());
        return userConverter.converter(user);
    }

    @Override
    public void updateInfo(UpdateUserRequest request) {
        User updateUser = userConverter.converter(request);
        updateUser.setId(SecurityUtil.getUserId());

        if (StringUtils.isNotEmpty(request.getPassword())) {
            updateUser.setPassword(request.getPassword());
        }
        if (Boolean.FALSE.equals(updateById(updateUser))) {
            throw new SysException(SysExceptionEnum.UPDATE_ERROR.getDescription());
        }
    }

    @Override
    public void logOut() {
        String loginRedisKey = SbUtil.loginRedisKey(SecurityUtil.getToken());
        if (Boolean.TRUE.equals(redisTemplate.hasKey(loginRedisKey))) {
            redisTemplate.delete(loginRedisKey);
        }
    }

    @Override
    public cn.j3code.config.vo.feign.user.UserVO getUserInfoById(Long userId) {
        User user = getById(userId);
        if (Objects.isNull(user)) {
            throw new GlobalFeignException("数据不存在");
        }

        return userConverter.converterToVo(user);
    }

    @Override
    public List<cn.j3code.config.vo.feign.user.UserVO> getUserInfoByIds(Long[] userIds) {
        List<User> userList = lambdaQuery()
                .in(User::getId, Arrays.asList(userIds))
                .list();
        return userConverter.converterPoToFeignList(userList);
    }

    @Override
    public List<cn.j3code.config.vo.feign.user.UserVO> getUserInfoByNickName(String nickName) {
        List<User> userList = lambdaQuery()
                .like(User::getNickName, nickName)
                .list();
        return userConverter.converterPoToFeignList(userList);
    }

    @Override
    public UserVO infoById(Long id) {
        User user = Objects.requireNonNull(getById(id), SysExceptionEnum.NOT_DATA_ERROR.getDescription());
        UserVO userVO = userConverter.converter(user);
        userVO.setOpenid("");
        userVO.setPhone(DesensitizedUtil.mobilePhone(userVO.getPhone()));
        // 获取用户的关注信息
        userVO.setFollowInfo(followFeignClient.userFollowInfo(id, Objects.isNull(SecurityUtil.getUserId()) ? 0L : SecurityUtil.getUserId()));
        return userVO;
    }
}




