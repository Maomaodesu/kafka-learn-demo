package cn.j3code.community.service.impl;

import cn.j3code.community.mapper.UserFollowerMapper;
import cn.j3code.community.po.UserFollower;
import cn.j3code.community.service.UserFollowerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author J3code
 * @description 针对表【sb_user_follower】的数据库操作Service实现
 * @createDate 2023-09-03 11:29:04
 */
@Slf4j
@AllArgsConstructor
@Service
public class UserFollowerServiceImpl extends ServiceImpl<UserFollowerMapper, UserFollower>
        implements UserFollowerService {


    @Override
    public void follower(UserFollower follower) {
        getBaseMapper().follower(follower);
    }
}




