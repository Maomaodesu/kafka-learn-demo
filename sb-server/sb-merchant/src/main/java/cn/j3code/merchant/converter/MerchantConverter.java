package cn.j3code.merchant.converter;

import cn.j3code.config.vo.feign.merchant.MerchantFeignInfoVO;
import cn.j3code.merchant.api.v1.request.UpdateMerchantRequest;
import cn.j3code.merchant.api.v1.vo.HomeMerchantVO;
import cn.j3code.merchant.api.v1.vo.MerchantVO;
import cn.j3code.merchant.po.Merchant;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/**
 * @author J3
 * @package cn.j3code.merchant.converter
 * @createTime 2023/7/3 - 17:36
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface MerchantConverter {
    MerchantVO converter(Merchant merchant);

    Merchant converter(UpdateMerchantRequest request);

    HomeMerchantVO converterToHome(Merchant merchant);

    MerchantFeignInfoVO converterToFeignVO(Merchant one);
}
