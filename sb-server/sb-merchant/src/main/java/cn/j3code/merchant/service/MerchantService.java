package cn.j3code.merchant.service;

import cn.j3code.config.vo.feign.merchant.MerchantFeignInfoVO;
import cn.j3code.merchant.api.v1.request.UpdateMerchantRequest;
import cn.j3code.merchant.api.v1.vo.MerchantVO;
import cn.j3code.merchant.api.v1.vo.OpenMerchantMoneyVO;
import cn.j3code.merchant.api.v1.vo.OpenMerchantQrCodeVO;
import cn.j3code.merchant.po.Merchant;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 */
public interface MerchantService extends IService<Merchant> {
    MerchantVO info();

    OpenMerchantMoneyVO openMerchantMoney(Integer year);

    OpenMerchantQrCodeVO getOpenMerchantQrCode(Integer year);

    void openMerchantSuccess(HttpServletRequest request, HttpServletResponse response);

    MerchantVO verifyPay(String orderNumber);

    void update(UpdateMerchantRequest request);

    void checkOpenMerchantOrderStatus();

    MerchantFeignInfoVO infoByUserId(Long userId);

    MerchantFeignInfoVO infoByMerchantId(Long merchantId);

    void checkMerchantStatus();

    MerchantVO infoById(Long id);
}
