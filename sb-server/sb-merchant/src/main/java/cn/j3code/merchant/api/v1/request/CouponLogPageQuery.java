package cn.j3code.merchant.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import cn.j3code.config.enums.CouponLogStatusEnum;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.request
 * @createTime 2023/9/13 - 14:48
 * @description
 */
@Data
public class CouponLogPageQuery extends QueryPage {

    /**
     * 优惠券id
     */
    @NotBlank(message = "优惠券id不为空")
    private String couponId;

    /**
     * 使用状态
     */
    private CouponLogStatusEnum logStatus;
}
