package cn.j3code.user.api.feign;

import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.vo.feign.user.UserVO;
import cn.j3code.user.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author J3
 * @package cn.j3code.user.api.feign
 * @createTime 2023/7/6 - 10:18
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/user")
@AllArgsConstructor
public class UserFeignApi {
    private final UserService userService;

    @GetMapping("/getUserInfoById")
    public UserVO getUserInfoById(@RequestParam("userId") Long userId){
        return userService.getUserInfoById(userId);
    }

    @GetMapping("/getUserInfoByIds")
    public List<UserVO> getUserInfoByIds(@RequestParam("userIds") Long[] userIds){
        return userService.getUserInfoByIds(userIds);
    }

    /**
     * 根据用户昵称获取用户信息
     *
     * @param nickName 用户昵称
     * @return
     */
    public @GetMapping("/getUserInfoByNickName")
    List<UserVO> getUserInfoByNickName(@RequestParam("nickName")String nickName){
        return userService.getUserInfoByNickName(nickName);
    }
}
