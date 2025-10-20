package cn.j3code.merchant.api.v1.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/7/13 - 16:11
 * @description
 */
@Data
public class HomeCommodityVO {

    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 商户名称
     */
    private String merchantName;

    /**
     * 头图
     */
    private String headUrl;

    /**
     * 商户头像
     */
    private String headViewUrl;

    /**
     * 价格收费
     */
    private BigDecimal price;

    /**
     * 是否收费
     */
    private Boolean charge;

    /**
     * 类型
     */
    private String type;

    /**
     * 描述
     */
    private String description;

    /**
     * 浏览量
     */
    private Integer views;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
