package cn.j3code.merchant.api.v1.vo;

import cn.j3code.merchant.po.Commodity;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/7/13 - 17:46
 * @description
 */
@Data
public class HomeCommodityInfoVO {
    /*
    商品详情包括商品信息，商品评论信息
     */
    private Commodity commodity;

    /**
     * 支付，true：已支付，false：未支付
     */
    private Boolean pay = Boolean.FALSE;

    private HomeMerchantVO homeMerchantVO;

    // 评论信息(后期加入)

    /**
     * 评论数量
     */
    private Integer commentCount;
}
