package cn.j3code.merchant.api.v1.vo;

import cn.j3code.config.enums.MerchantStatusEnum;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/8/1 - 17:55
 * @description
 */
@Data
public class HomeMerchantVO {
    /**
     * 商户名称
     */
    private String merchantName;

    /**
     * 商户联系方式
     */
    private String phone;

    /**
     * 商户类型：商户的类型，例如餐饮、零售、服务等
     */
    private String merchantType;

    /**
     * 商户简介
     */
    private String intro;
    /**
     * 状态（有效、过期、封禁）
     */
    private MerchantStatusEnum status;

    /**
     * 评分
     */
    private Double mark;

    /**
     * 头图
     */
    private String headViewUrl;
}
