package cn.j3code.order.api.v1.request;

import cn.j3code.config.enums.PayStatusEnum;
import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

import java.time.LocalDate;

/**
 * @author J3
 * @package cn.j3code.order.api.v1.request
 * @createTime 2023/8/3 - 10:05
 * @description
 */
@Data
public class OrderPageQuery extends QueryPage {
    /**
     * 支付状态
     */
    private PayStatusEnum payStatus;

    /**
     * 商品名称
     */
    private String commodityName;

    /**
     * 用户id，代码自动设置
     */
    private Long userId;
    /**
     * 商户id，代码自动设置
     */
    private Long merchantId;

    /**
     * 订单创建时间
     */
    private LocalDate startTime;
    private LocalDate endTime;
}
