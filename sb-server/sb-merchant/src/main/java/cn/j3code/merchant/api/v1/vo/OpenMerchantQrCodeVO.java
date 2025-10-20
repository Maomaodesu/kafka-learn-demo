package cn.j3code.merchant.api.v1.vo;

import cn.j3code.config.vo.pay.PayBaseInfo;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/7/4 - 23:18
 * @description
 */
@Accessors(chain = true)
@Data
public class OpenMerchantQrCodeVO extends PayBaseInfo {
}
