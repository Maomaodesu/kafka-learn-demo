package cn.j3code.config.vo.feign.commodity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.config.vo.feign.commodity
 * @createTime 2023/7/22 - 16:29
 * @description
 */
@Data
@Accessors(chain = true)
public class CommodityVO {
    private Long id;

    /**
     * 商户id
     */
    private Long merchantId;

    /**
     * 名称
     */
    private String name;

    /**
     * 头图
     */
    private String headUrl;

    /**
     * 是否收费
     */
    private Boolean charge;

    /**
     * 价格收费
     */
    private BigDecimal price;

    /**
     * 类型
     */
    private String type;

    /**
     * 描述
     */
    private String description;

    /**
     * 内容
     */
    private String content;

    /**
     * 浏览量
     */
    private Integer views;

    /**
     * 是否下架
     */
    private Boolean delist;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     *
     */
    private LocalDateTime updateTime;
}
