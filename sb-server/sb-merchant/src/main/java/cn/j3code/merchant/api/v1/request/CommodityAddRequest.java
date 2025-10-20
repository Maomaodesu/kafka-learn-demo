package cn.j3code.merchant.api.v1.request;

import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/7/17 - 22:44
 * @description
 */
@Data
public class CommodityAddRequest {

    /**
     * id,不传：新增，传：修改
     */
    private Long id;

    /**
     * 名称
     */
    @NotBlank(message = "商品名称不为空")
    private String name;

    /**
     * 头图
     */
    @NotBlank(message = "商品头图不为空")
    private String headUrl;

    /**
     * 是否收费
     */
    @NotNull(message = "是否收费不为空")
    private Boolean charge;

    /**
     * 价格收费
     */
    private BigDecimal price;

    /**
     * 类型
     */
    @NotBlank(message = "类型不为空")
    @Length(max = 10, message = "类型长度需小于等于 10")
    private String type;

    /**
     * 描述
     */
    @NotBlank(message = "描述不为空")
    private String description;

    /**
     * 内容
     */
    @NotBlank(message = "内容不为空")
    private String content;

    /**
     * 是否下架
     */
    @NotNull(message = "是否上下架不为空")
    private Boolean delist;
}
