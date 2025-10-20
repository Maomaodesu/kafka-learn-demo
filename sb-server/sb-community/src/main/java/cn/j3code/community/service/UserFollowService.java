package cn.j3code.community.service;

import cn.j3code.community.api.v1.request.FollowUserInfoPageRequest;
import cn.j3code.community.api.v1.vo.FollowUserInfoVO;
import cn.j3code.community.po.UserFollow;
import cn.j3code.config.enums.FollowStatusEnum;
import cn.j3code.config.vo.feign.community.FollowVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author J3code
* @description 针对表【sb_user_follow】的数据库操作Service
* @createDate 2023-09-03 11:28:47
*/
public interface UserFollowService extends IService<UserFollow> {

    void follow(Long userId, FollowStatusEnum status);

    FollowVO userFollowInfo(Long id, Long userId);

    IPage<FollowUserInfoVO> followUserPage(FollowUserInfoPageRequest request);

    IPage<FollowUserInfoVO> followerUserPage(FollowUserInfoPageRequest request);
}
