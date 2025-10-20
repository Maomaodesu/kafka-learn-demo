package cn.j3code.community.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.vo.feign.user.UserVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author J3
 * @package cn.j3code.merchant.client.feign
 * @createTime 2023/7/6 - 10:24
 * @description
 */
@FeignClient(value = ServerNameConstants.USER, path = "/feign/user", contextId = "UserFeignClient")
public interface UserFeignClient {
    /**
     * 根据用户id获取用户信息
     *
     * @param userIds 用户ids
     * @return
     */
    @GetMapping("/getUserInfoByIds")
    List<UserVO> getUserInfoByIds(@RequestParam("userIds") Long[] userIds);

    /**
     * 根据用户昵称获取用户信息
     *
     * @param nickName 用户昵称
     * @return
     */
    @GetMapping("/getUserInfoByNickName")
    List<UserVO> getUserInfoByNickName(@RequestParam("nickName") String nickName);
}
