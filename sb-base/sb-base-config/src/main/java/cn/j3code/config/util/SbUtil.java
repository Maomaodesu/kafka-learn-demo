package cn.j3code.config.util;

import cn.hutool.core.lang.UUID;
import cn.j3code.config.constant.ServerNameConstants;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.config.util
 * @createTime 2023/2/4 - 13:41
 * @description
 */
public class SbUtil {


    /**
     * 生成 token
     *
     * @return
     */
    public static String getTokenStr() {
        return UUID.randomUUID().toString().replaceAll("-", "") + UUID.randomUUID().toString().replaceAll("-", "");
    }

    /**
     * 根据 token 生成 一个存储 登录 的 key
     *
     * @param token
     * @return
     */
    public static String loginRedisKey(String token) {
        return ServerNameConstants.AUTH_KEY + token;
    }

    /**
     * 管理员登录key
     *
     * @param token
     * @return
     */
    public static String adminLoginRedisKey(String token) {

        return ServerNameConstants.AUTH_KEY + "admin:" + token;
    }

    /**
     * 根据图形验证码，生成 一个存储 图形验证码 的 key
     *
     * @param code
     * @return
     */
    public static String captchaRedisKey(String code) {

        return ServerNameConstants.CAPTCHA_KEY + code;
    }

    /**
     * 根据 短信验证码 生成 一个存储 短信验证码 的 key
     *
     * @param code 验证码
     * @return
     */
    public static String smsRedisKey(String code) {

        return ServerNameConstants.SMS_KEY + code;
    }

    /**
     * 根据订单id，生成一个存储 阿里支付公钥 的 key
     *
     * @param outTradeNo 订单id
     * @return
     */
    public static String alipayPublicKeyRedisKey(String outTradeNo) {

        return ServerNameConstants.ALI_PAY_PUBLIC_KEY + outTradeNo;
    }

    /**
     * 验证手机号格式
     *
     * @param phone
     * @return
     */
    public static Boolean checkPhone(String phone) {
        Pattern pattern = Pattern.compile(ServerNameConstants.PHONE_REGEX);
        Matcher matcher = pattern.matcher(phone);
        return matcher.matches();
    }

    public static BigDecimal calculateBuyMerchantMoney(Integer year, Double expense) {
        /*
        计算规则：
        年限 * 每年单价 * (1 - 0.05 * (年限 - 1))
        如：
        1 * 300 * (1 - 0.05 * (1 - 1)) = 300 元
        2 * 300 * (1 - 0.05 * (2 - 1)) = 570 元
        3 * 300 * (1 - 0.05 * (3 - 1)) = 810 元
         */
        return new BigDecimal(year * expense * (1 - 0.05D * (year - 1))).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 计算支付二维码过期时间
     *
     * @param now
     * @return
     */
    public static LocalDateTime getQrCodeExpirationTime(LocalDateTime now) {
        if (Objects.isNull(now)) {
            now = LocalDateTime.now();
        }
        // 一个小时四十五分钟后过期
        return now.plusHours(1).plusMinutes(45);
    }


    /**
     * 根据 ip 获取 ip 黑名单 key
     *
     * @param ip
     * @return
     */
    public static String getIpBlacklistKey() {
        return ServerNameConstants.IP_BLACK_LIST_KEY;
    }

    /**
     * 商品浏览量 key
     *
     * @param commodityId 商品 id
     * @return
     */
    public static String getCommodityViewsKey(Long commodityId) {
        if (Objects.isNull(commodityId)) {
            return ServerNameConstants.COMMODITY_VIEW_KEY;
        }
        return ServerNameConstants.COMMODITY_VIEW_KEY + commodityId;
    }


    /**
     * 将驼峰转为下划线
     *
     * @param str
     * @return
     */
    public static String xXTox_x(String str) {
        if (StringUtils.isBlank(str)) {
            return str;
        }
        Pattern compile = Pattern.compile("[A-Z]");
        Matcher matcher = compile.matcher(str);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(sb, "_" + matcher.group(0).toLowerCase());
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    /**
     * 将下划线转为驼峰
     *
     * @param str
     * @return
     */
    public static String x_xToxX(String str) {
        if (StringUtils.isBlank(str)) {
            return str;
        }
        str = str.toLowerCase();
        Pattern compile = Pattern.compile("_[a-z]");
        Matcher matcher = compile.matcher(str);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(sb, matcher.group(0).toUpperCase().replace("_", ""));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }


    public static String getItemLikeKey(String itemId) {
        return ServerNameConstants.ITEM_LIKE_KEY + itemId;
    }

    public static String getCommodityTypeRedisKey() {
        return ServerNameConstants.COMMODITY_TYPE_KEY;
    }

    public static String couponInfoKey(Long id) {

        return ServerNameConstants.COUPON_INFO_KEY + id;
    }

    public static String getNextSendSmsRedisKey(String sendSmsTypeEnumValue, String phone) {
        return ServerNameConstants.NEXT_SEND_SMS_KEY + sendSmsTypeEnumValue + ":" + phone;
    }
}
