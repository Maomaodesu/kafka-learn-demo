package cn.j3code.merchant.service;

import cn.j3code.config.request.OrderPanelRequest;
import cn.j3code.config.vo.feign.commodity.CommodityVO;
import cn.j3code.merchant.api.v1.request.CommodityAddRequest;
import cn.j3code.merchant.api.v1.request.HomeCommodityPageQuery;
import cn.j3code.merchant.api.v1.request.MerchantCommodityPageQuery;
import cn.j3code.merchant.api.v1.vo.*;
import cn.j3code.merchant.po.Commodity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 *
 */
public interface CommodityService extends IService<Commodity> {

    HomeCommodityPageInfoVO homeCommodityPage(HomeCommodityPageQuery query);

    IPage<MerchantCommodityVO> merchantCommodityPage(MerchantCommodityPageQuery query);

    HomeCommodityInfoVO homeCommodityInfo(Long id);

    void saveOrUpdate(CommodityAddRequest request);

    void delist(Long id, Boolean delist);

    void delete(Long id);

    void fillCommodityViews();

    LookCommodityContentVO lookCommodityContent(Long id);
    List<CommodityVO> getCommodityListByIds(Long[] ids);

    MerchantCommodityVO merchantCommodityInfo(Long id, Long merchantId);

    Integer getForSaleCommodityNumber(OrderPanelRequest request);

    Integer getCommodityLookNumber(OrderPanelRequest request);
}
