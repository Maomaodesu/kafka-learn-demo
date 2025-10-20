package cn.j3code.merchant.service;

import cn.j3code.merchant.api.v1.request.AliPayConfigAddRequest;
import cn.j3code.merchant.api.v1.vo.AliPayConfigVO;
import cn.j3code.merchant.po.AliPayConfig;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 *
 */
public interface AliPayConfigService extends IService<AliPayConfig> {

    void saveOrUpdate(AliPayConfigAddRequest request);

    AliPayConfigVO info();

    List<cn.j3code.config.vo.feign.payconfig.AliPayConfigVO> getAliPayConfigListByIds(Long[] merchantIds);
}
