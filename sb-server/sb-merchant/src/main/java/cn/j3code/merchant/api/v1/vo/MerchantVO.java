package cn.j3code.merchant.api.v1.vo;

import cn.j3code.merchant.po.Merchant;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/7/3 - 17:28
 * @description
 */
@Data
public class MerchantVO extends Merchant {
    /**
     * 商户是否存在，false：不存在，true：存在
     */
    private Boolean exist;
}
