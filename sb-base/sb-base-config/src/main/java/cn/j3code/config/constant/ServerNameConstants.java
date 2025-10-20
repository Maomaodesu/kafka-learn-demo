package cn.j3code.config.constant;

import java.time.Duration;
import java.util.Set;

/**
 * @author J3（about：https://j3code.cn）
 * @package cn.j3code.config.constant
 * @createTime 2022/12/30 - 22:59
 * @description
 */
public class ServerNameConstants {

    /**
     * 缓存相关
     */
    public final static String SYS = "small-boss";

    public final static String AUTH_KEY = SYS + ":login:";
    public final static String CAPTCHA_KEY = SYS + ":captcha:";
    public final static String SMS_KEY = SYS + ":SMS:";
    public final static String COMMODITY_VIEW_KEY = SYS + ":commodity-view:";
    public final static String ALI_PAY_PUBLIC_KEY = SYS + ":alipay-public-key:";

    public final static String ITEM_LIKE_KEY = SYS + ":item-like:";

    public final static String COMMODITY_TYPE_KEY = SYS + ":commodity-type";

    public final static String COUPON_INFO_KEY = SYS + ":coupon-info:";

    public final static String NEXT_SEND_SMS_KEY = SYS + ":next-send-sms:";
    /**
     * ip 黑名单 key
     */
    public final static String IP_BLACK_LIST_KEY = SYS + ":ip-blacklist";
    public final static Duration AUTH_KEY_EXPIRED_TIME = Duration.ofDays(2);
    public final static Duration CAPTCHA_KEY_EXPIRED_TIME = Duration.ofMinutes(20);
    public final static Duration SMS_KEY_EXPIRED_TIME = Duration.ofMinutes(5);
    public final static Duration COMMODITY_TYPE_KEY_EXPIRED_TIME = Duration.ofDays(2);

    public final static Duration NEXT_SEND_SMS_KEY_EXPIRED_TIME = Duration.ofMinutes(1);

    /**
     * 手机号码正则
     */
    public final static String PHONE_REGEX = "^(13[0-9]|14[01456879]|15[0-35-9]|16[2567]|17[0-8]|18[0-9]|19[0-35-9])\\d{8}$";

    /**
     * 服务名称相关
     */
    public final static String USER = "sb-user";

    public final static String OTHER = "sb-other";
    public final static String ORDER = "sb-order";

    public final static String MERCHANT = "sb-merchant";

    public final static String COMMUNITY = "sb-community";



    /**
     * 其它
     */

    /**
     * 固定本地ip
     */
    public final static Set<String> LOCAL_IPS = Set.of("192.168", "x.0.0.1", "127.0.0.1", "localhost");
}
