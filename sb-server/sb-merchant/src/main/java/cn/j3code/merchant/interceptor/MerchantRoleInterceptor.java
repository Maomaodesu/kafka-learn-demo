package cn.j3code.merchant.interceptor;

import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.merchant.api.v1.vo.MerchantVO;
import cn.j3code.merchant.po.Merchant;
import cn.j3code.merchant.service.MerchantService;
import cn.j3code.merchant.util.MerchantSecurityUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import java.util.Set;

/**
 * @author J3
 * @package cn.j3code.merchant.interceptor
 * @createTime 2023/7/12 - 16:57
 * @description 商户角色拦截器，商户相关功能，只许开通商户的用户访问
 */
@Slf4j
@Component
@AllArgsConstructor
public class MerchantRoleInterceptor implements HandlerInterceptor {

    private final ApplicationContext applicationContext;

    /**
     * 不验证商户角色的 url
     */
    private static Set<String> notMerchantRoleUrl = Set.of(
            "/commodity/lookCommodityContent",
            "/commodity/homeCommodityInfo",
            "/coupon/infoById",
            "/couponLog/create",
            "/couponLog/mePage"
    );

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 根据登录人信息，获取商户信息
        MerchantVO info = applicationContext.getBean(MerchantService.class).info();

        // 判断是否需要验证商户角色的 url
        Boolean existNotRoleUrl = Boolean.FALSE;
        String url = request.getRequestURI();
        for (String notUrl : notMerchantRoleUrl) {
            if (url.contains(notUrl)) {
                existNotRoleUrl = Boolean.TRUE;
                continue;
            }
        }

        if (Boolean.FALSE.equals(existNotRoleUrl)) {
            // 不存在需要放行的 url ，所以需要验证请求的用户是否为 商户
            if (!info.getExist()) {
                // 没开通商户，报错
                throw new SysException(SysExceptionEnum.NOT_OPEN_MERCHANT_ERROR);
            }

            if (LocalDate.now().isAfter(info.getExpirationTime())) {
                // 已过期，重新开通
                throw new SysException("商户已过期，请重新开通！");
            }
        }

        // 存储商户信息
        Merchant merchant = new Merchant();
        merchant.setId(info.getId());
        merchant.setUserId(info.getUserId());
        merchant.setMerchantName(info.getMerchantName());
        merchant.setPhone(info.getPhone());
        merchant.setMerchantType(info.getMerchantType());
        merchant.setIntro(info.getIntro());
        merchant.setExpirationTime(info.getExpirationTime());
        merchant.setStatus(info.getStatus());
        merchant.setMark(info.getMark());
        merchant.setHeadViewUrl(info.getHeadViewUrl());
        merchant.setOther(info.getOther());

        MerchantSecurityUtil.setMerchant(merchant);
        // 放行
        return HandlerInterceptor.super.preHandle(request, response, handler);
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        // 移除
        MerchantSecurityUtil.remove();
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }
}
