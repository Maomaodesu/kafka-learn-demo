package cn.j3code.merchant.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.merchant.api.v1.vo.PanelVO;
import cn.j3code.merchant.service.PanelService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @folder 用户端/数据面板
 * @package cn.j3code.merchant.api.v1.controller
 * @createTime 2023/9/16 - 10:55
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/panel")
public class PanelController {

    private final PanelService panelService;


    /**
     * 数据面板
     * @param startTime
     * @param endTime
     * @return
     */
    @GetMapping("/data")
    public PanelVO data(
            @RequestParam("startTime") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startTime,
            @RequestParam("endTime") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endTime
    ) {
        return panelService.data(startTime, endTime);
    }
}
