package cn.j3code.merchant.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author J3
 * @package cn.j3code.merchant.client.feign
 * @createTime 2023/8/8 - 9:08
 * @description
 */
@FeignClient(value = ServerNameConstants.COMMUNITY, path = "/feign/commodityComment", contextId = "CommodityCommentClient")
public interface CommodityCommentClient {

    @GetMapping("/getCommentCount")
    Integer getCommentCount(@RequestParam("itemId") Long itemId);

}
