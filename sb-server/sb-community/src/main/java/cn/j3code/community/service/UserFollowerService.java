package cn.j3code.community.service;

import cn.j3code.community.po.UserFollower;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author J3code
 * @description 针对表【sb_user_follower】的数据库操作Service
 * @createDate 2023-09-03 11:29:04
 */
public interface UserFollowerService extends IService<UserFollower> {
    void follower(UserFollower follower);
}
