package cn.j3code.merchant.service;

import cn.j3code.merchant.api.v1.vo.PanelVO;

import java.time.LocalDate;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.service
 * @createTime 2023/9/16 - 11:03
 * @description
 */
public interface PanelService {
    PanelVO data(LocalDate startTime, LocalDate endTime);
}
