package cn.j3code.community.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

/**
 * @author J3
 * @package cn.j3code.community.api.v1.request
 * @createTime 2023/8/10 - 18:28
 * @description
 */
@Data
public class MerchantCommodityCommentPageRequest extends QueryPage {
    /**
     * 商户id，代码自定填充
     */
    private Long merchantId;

    /**
     * 商品id
     */
    private String commodityId;

    /**
     * 用户昵称
     */
    private String nickName;
    private List<Long> userIdList;

    /**
     * 创建时间
     */
    private LocalDate startTime;
    private LocalDate endTime;
}
