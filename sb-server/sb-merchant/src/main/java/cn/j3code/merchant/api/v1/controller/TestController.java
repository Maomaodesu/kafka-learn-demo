package cn.j3code.merchant.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.vo.feign.user.UserVO;
import cn.j3code.merchant.client.feign.UserFeignClient;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @folder 用户端/测试接口
 * @package cn.j3code.user.api.v1.controller
 * @createTime 2023/6/27 - 15:00
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.OPEN + "/test")
public class TestController {

    private final UserFeignClient userFeignClient;

    @GetMapping("/getUserInfoTest")
    public UserVO getUserInfoTest(@RequestParam("userId") Long userId){
        return userFeignClient.getUserInfoById(userId);
    }

}
