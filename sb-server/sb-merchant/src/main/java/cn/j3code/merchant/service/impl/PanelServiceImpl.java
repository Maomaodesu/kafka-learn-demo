package cn.j3code.merchant.service.impl;

import cn.j3code.config.request.OrderPanelRequest;
import cn.j3code.config.vo.feign.order.OrderPanelVO;
import cn.j3code.merchant.api.v1.vo.PanelVO;
import cn.j3code.merchant.client.feign.OrderFeignClient;
import cn.j3code.merchant.service.CommodityService;
import cn.j3code.merchant.service.PanelService;
import cn.j3code.merchant.util.MerchantSecurityUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Objects;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.service.impl
 * @createTime 2023/9/16 - 11:03
 * @description
 */
@Slf4j
@AllArgsConstructor
@Service
public class PanelServiceImpl implements PanelService {
    private final CommodityService commodityService;
    private final OrderFeignClient orderFeignClient;

    @Override
    public PanelVO data(LocalDate startTime, LocalDate endTime) {
        PanelVO panelVO = new PanelVO();
        OrderPanelRequest request = new OrderPanelRequest();
        request.setMerchantId(MerchantSecurityUtil.getMerchantId());
        request.setStartTime(startTime);
        request.setEndTime(endTime);
        panelVO.setForSaleCommodityNumber(commodityService.getForSaleCommodityNumber(request));
        panelVO.setCommodityLookNumber(commodityService.getCommodityLookNumber(request));

        if (Objects.isNull(panelVO.getCommodityLookNumber())){
            panelVO.setCommodityLookNumber(0);
        }
        OrderPanelVO orderPanelVO = orderFeignClient.orderPanelData(request);
        panelVO.setOrderNumber(orderPanelVO.getOrderNumber());
        panelVO.setPayYesOrderNumber(orderPanelVO.getPayYesOrderNumber());
        panelVO.setTotalMoney(orderPanelVO.getTotalMoney());

        return panelVO;
    }
}
