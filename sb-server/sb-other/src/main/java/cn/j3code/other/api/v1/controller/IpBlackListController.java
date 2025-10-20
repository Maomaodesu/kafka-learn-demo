package cn.j3code.other.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @folder 用户端/ip黑名单接口
 * @package cn.j3code.other.api.v1.controller
 * @createTime 2023/7/11 - 16:09
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/ipBlackList")
public class IpBlackListController {



}
