package cn.j3code.user.service;

import cn.j3code.user.api.v1.request.UpdateUserRequest;
import cn.j3code.user.api.v1.vo.UserVO;
import cn.j3code.user.po.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author J3code
* @description 针对表【sb_user】的数据库操作Service
* @createDate 2023-06-11 15:01:39
*/
public interface UserService extends IService<User> {

    UserVO info();

    void updateInfo(UpdateUserRequest request);

    void logOut();

    cn.j3code.config.vo.feign.user.UserVO getUserInfoById(Long userId);

    List<cn.j3code.config.vo.feign.user.UserVO> getUserInfoByIds(Long[] userIds);

    List<cn.j3code.config.vo.feign.user.UserVO> getUserInfoByNickName(String nickName);

    UserVO infoById(Long id);
}
