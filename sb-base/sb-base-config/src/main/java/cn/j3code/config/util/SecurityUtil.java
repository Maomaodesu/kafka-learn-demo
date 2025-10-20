package cn.j3code.config.util;

import java.util.Map;
import java.util.Objects;

/**
 * @author J3（about：https://j3code.cn）
 * @package cn.j3code.config.util
 * @createTime 2022/11/30 - 22:45
 * @description
 */
public class SecurityUtil {

    private static ThreadLocal<Map<String, Object>> userThreadLocal = new ThreadLocal<>();

    public static ThreadLocal<Map<String, Object>> getUserThreadLocal() {
        return userThreadLocal;
    }

    public static void addConfig(Map<String, Object> user) {
        userThreadLocal.set(user);
    }

    public static void remove() {
        userThreadLocal.remove();
    }


    public static String getPhone() {
        Object phone = userThreadLocal.get().get("phone");

        return Objects.isNull(phone) ? "" : phone.toString();
    }

    public static String getNickname() {
        Object nickname = userThreadLocal.get().get("nickname");

        return Objects.isNull(nickname) ? "" : nickname.toString();
    }

    public static Long getUserId() {
        Object userId = userThreadLocal.get().get("id");

        return Objects.isNull(userId) ? null : Long.parseLong(userId.toString()) > 0 ? Long.parseLong(userId.toString()) : null;
    }

    public static String get(String key) {
        Object value = userThreadLocal.get().get(key);

        return Objects.isNull(value) ? "" : value.toString();
    }

    public static String getToken() {
        Object token = userThreadLocal.get().get("token");

        return Objects.isNull(token) ? "" : token.toString();
    }

    public static String getIp() {
        Object ip = userThreadLocal.get().get("ip");

        return Objects.isNull(ip) ? "" : ip.toString();
    }

    /**
     * 是否为商户,1 是，0 不是
     * @return
     */
    public static Integer getMerchant() {
        Object merchant = userThreadLocal.get().get("merchant");

        return Objects.isNull(merchant) ? 0 : Integer.parseInt(merchant.toString());
    }

    public static Long getMerchantId() {
        Object merchantId = userThreadLocal.get().get("merchantId");

        return Objects.isNull(merchantId) ? null : Long.parseLong(merchantId.toString());
    }
}
