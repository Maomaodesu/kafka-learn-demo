package cn.j3code.merchant.api.v1.vo;

import cn.j3code.merchant.po.CouponLog;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/9/13 - 14:45
 * @description
 */
@Data
public class CouponLogVO extends CouponLog {
    /**
     * 头像
     */
    private String avatarUrl;

    /**
     * 昵称
     */
    private String nickName;

    /**
     * 商品名称
     */
    private String commodityName;

    /**
     * 商品id
     */
    private Long commodityId;

    /**
     * 优惠券备注
     */
    private String remark;

    /**
     * 优惠金额
     */
    private BigDecimal money;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime startTime;

    /**
     * 过期时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime endTime;
}
