package cn.j3code.merchant.service.impl;

import cn.j3code.config.exception.SysException;
import cn.j3code.merchant.api.v1.request.AliPayConfigAddRequest;
import cn.j3code.merchant.api.v1.vo.AliPayConfigVO;
import cn.j3code.merchant.converter.AliPayConfigConverter;
import cn.j3code.merchant.mapper.AliPayConfigMapper;
import cn.j3code.merchant.po.AliPayConfig;
import cn.j3code.merchant.service.AliPayConfigService;
import cn.j3code.merchant.util.MerchantSecurityUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class AliPayConfigServiceImpl extends ServiceImpl<AliPayConfigMapper, AliPayConfig>
        implements AliPayConfigService {

    private final AliPayConfigConverter aliPayConfigConverter;

    @Override
    public void saveOrUpdate(AliPayConfigAddRequest request) {
        AliPayConfig aliPayConfig = aliPayConfigConverter.converter(request);
        aliPayConfig.setMerchantId(MerchantSecurityUtil.getMerchantId());
        if (Objects.isNull(request.getId())) {
            save(aliPayConfig);
            return;
        }

        AliPayConfig payConfig = lambdaQuery()
                .eq(AliPayConfig::getId, aliPayConfig.getId())
                .eq(AliPayConfig::getMerchantId, aliPayConfig.getMerchantId())
                .one();
        if (Objects.isNull(payConfig)) {
            throw new SysException("数据不对，修改失败！");
        }
        updateById(aliPayConfig);
    }

    @Override
    public AliPayConfigVO info() {
        AliPayConfig payConfig = lambdaQuery()
                .eq(AliPayConfig::getMerchantId, MerchantSecurityUtil.getMerchantId())
                .one();
        return aliPayConfigConverter.converter(payConfig);
    }

    @Override
    public List<cn.j3code.config.vo.feign.payconfig.AliPayConfigVO> getAliPayConfigListByIds(Long[] merchantIds) {
        List<AliPayConfig> aliPayConfigList = lambdaQuery()
                .in(AliPayConfig::getMerchantId, List.of(merchantIds))
                .list();
        return aliPayConfigConverter.converterToFeignVO(aliPayConfigList);
    }
}