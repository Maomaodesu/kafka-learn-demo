package cn.j3code.merchant.api.v1.vo;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/7/21 - 22:42
 * @description
 */
@Data
@Accessors(chain = true)
public class LookCommodityContentVO {
    /**
     * 内容
     */
    private String content;

    /**
     * 支付，true：已支付，false：未支付
     */
    private Boolean pay;
}
