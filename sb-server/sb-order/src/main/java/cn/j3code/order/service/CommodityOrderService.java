package cn.j3code.order.service;

import cn.j3code.config.request.OrderPanelRequest;
import cn.j3code.config.vo.feign.order.OrderPanelVO;
import cn.j3code.order.api.v1.request.OrderEvaluateRequest;
import cn.j3code.order.api.v1.request.OrderPageQuery;
import cn.j3code.order.api.v1.vo.BuyCommodityInfoVO;
import cn.j3code.order.api.v1.vo.MerchantOrderVO;
import cn.j3code.order.api.v1.vo.UserOrderVO;
import cn.j3code.order.po.CommodityOrder;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
* @author J3code
* @description 针对表【sb_commodity_order】的数据库操作Service
* @createDate 2023-07-22 16:19:11
*/
public interface CommodityOrderService extends IService<CommodityOrder> {

    BuyCommodityInfoVO buyCommodity(Long commodityId, String offsetCode);

    String verifyPay(String orderNumber);

    void checkCommodityOrderStatus();

    void buyCommoditySuccess(HttpServletRequest request, HttpServletResponse response);

    IPage<UserOrderVO> userOrderPage(OrderPageQuery query);

    IPage<MerchantOrderVO> merchantOrderPage(OrderPageQuery query);

    void orderEvaluate(OrderEvaluateRequest request);

    void deleteOrderEvaluate(Long orderId);

    OrderPanelVO orderPanelData(OrderPanelRequest request);
}
