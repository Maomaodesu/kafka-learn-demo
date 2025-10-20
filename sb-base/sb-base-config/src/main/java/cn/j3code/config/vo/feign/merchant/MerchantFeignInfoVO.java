package cn.j3code.config.vo.feign.merchant;

import cn.j3code.config.enums.MerchantStatusEnum;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author J3
 * @package cn.j3code.config.vo.feign.merchant
 * @createTime 2023/8/3 - 10:44
 * @description
 */
@Data
public class MerchantFeignInfoVO {
    /**
     *
     */
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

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
     * 过期时间
     */
    private LocalDate expirationTime;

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

    /**
     * 其他（类似于扩展）
     */
    private String other;

    /**
     *
     */
    private LocalDateTime createTime;
}
