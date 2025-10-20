package cn.j3code.merchant.api.v1.request;

import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/7/12 - 17:54
 * @description
 */
@Data
public class UpdateMerchantRequest {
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
     * 头图
     */
    private String headViewUrl;

    /**
     * 其他（类似于扩展）
     */
    private String other;
}
