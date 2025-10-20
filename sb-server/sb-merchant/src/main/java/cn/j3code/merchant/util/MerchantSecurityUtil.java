package cn.j3code.merchant.util;

import cn.j3code.merchant.po.Merchant;
import com.alibaba.nacos.common.utils.Objects;

/**
 * @author J3
 * @package cn.j3code.merchant.util
 * @createTime 2023/7/13 - 10:00
 * @description
 */
public class MerchantSecurityUtil {
    private static ThreadLocal<Merchant> merchantThreadLocal = new ThreadLocal<>();

    public static ThreadLocal<Merchant> getMerchantThreadLocal() {
        return merchantThreadLocal;
    }

    public static void setMerchant(Merchant merchant) {
        merchantThreadLocal.set(merchant);
    }

    public static void remove() {
        merchantThreadLocal.remove();
    }

    public static Long getMerchantId() {
        if (Objects.isNull(merchantThreadLocal.get())){
            return null;
        }
        return merchantThreadLocal.get().getId();
    }

}
