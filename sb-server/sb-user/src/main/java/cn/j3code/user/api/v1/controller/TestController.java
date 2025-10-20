package cn.j3code.user.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.enums.SuccessFailStatusEnum;
import cn.j3code.user.po.SmsLog;
import cn.j3code.user.service.AuthService;
import cn.j3code.user.service.SmsLogService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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

    private final AuthService authService;
    private final SmsLogService smsLogService;

    /**
     * 测试发送短信
     */
    @GetMapping("/smsLogSaveTest")
    public void smsLogSaveTest(){
        smsLogService.save(new SmsLog().setPhone("13207920596")
                .setRemark("测试")
                .setStatus(SuccessFailStatusEnum.SUCCESS));
    }

    /**
     * 测试获取发送短信日志列表
     * @return
     */
    @GetMapping("/smsLogListTest")
    public List<SmsLog> smsLogListTest(){
        return smsLogService.list();
    }

}
