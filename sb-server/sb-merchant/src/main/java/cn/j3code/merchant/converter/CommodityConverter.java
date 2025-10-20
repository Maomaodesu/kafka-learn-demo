package cn.j3code.merchant.converter;

import cn.j3code.config.vo.feign.commodity.CommodityVO;
import cn.j3code.merchant.api.v1.request.CommodityAddRequest;
import cn.j3code.merchant.api.v1.vo.MerchantCommodityVO;
import cn.j3code.merchant.po.Commodity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.converter
 * @createTime 2023/7/17 - 22:59
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface CommodityConverter {
    Commodity converter(CommodityAddRequest request);

    List<CommodityVO> converterToFeignVO(List<Commodity> commodityList);
    CommodityVO converter(Commodity commodityList);

    MerchantCommodityVO converterMerchantVO(Commodity commodity);
}
