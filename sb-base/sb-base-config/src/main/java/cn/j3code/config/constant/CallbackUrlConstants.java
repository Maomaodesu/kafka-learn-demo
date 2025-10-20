package cn.j3code.config.constant;

/**
 * @author J3
 * @package cn.j3code.config.constant
 * @createTime 2023/7/5 - 16:34
 * @description
 */
public class CallbackUrlConstants {
    /**
     * 回调url
     */
    // public final static String HOST = "http://sb.j3code.cn:9820";
     public final static String HOST = "http://localhost:9620 ";
    public final static String ALI_CALLBACK_OPEN_MERCHANT_URL = HOST + "/sb-merchant/open-api/merchant/openMerchantSuccess";
    public final static String ALI_CALLBACK_BUY_COMMODITY_URL = HOST + "/sb-order/open-api/userOrder/buyCommoditySuccess";
    public final static String IMAGE_OPEN_URL = HOST + "/sb-other/open-api/resource/image/io/";


    /**
     * 前端访问地址
     */
     public final static String WEB_HOST = "http://localhost:9588";

    /**
     * 优惠券领取地址
     */
    public final static String COUPON_GET_URL = WEB_HOST + "/#/coupon?id=";
}
