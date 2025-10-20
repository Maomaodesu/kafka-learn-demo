package cn.j3code.merchant.converter;

import cn.j3code.merchant.api.v1.request.AliPayConfigAddRequest;
import cn.j3code.merchant.api.v1.vo.AliPayConfigVO;
import cn.j3code.merchant.po.AliPayConfig;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * @author J3
 * @package cn.j3code.merchant.converter
 * @createTime 2023/7/18 - 9:52
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface AliPayConfigConverter {
    AliPayConfig converter(AliPayConfigAddRequest request);

    AliPayConfigVO converter(AliPayConfig payConfig);

    List<cn.j3code.config.vo.feign.payconfig.AliPayConfigVO> converterToFeignVO(List<AliPayConfig> aliPayConfigList);
    cn.j3code.config.vo.feign.payconfig.AliPayConfigVO converterFeignVO(AliPayConfig aliPayConfigList);
}
