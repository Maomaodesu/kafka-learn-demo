package cn.j3code.order.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.request.AddCommodityCommentRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author J3
 * @package cn.j3code.order.client.feign
 * @createTime 2023/8/7 - 16:03
 * @description
 */
@FeignClient(value = ServerNameConstants.COMMUNITY, path = "/feign/commodityComment", contextId = "CommodityCommentFeignClient")
public interface CommodityCommentFeignClient {

    /**
     * 添加商品评论
     *
     * @param request
     */
    @PostMapping("/add")
    void add(@Validated @RequestBody AddCommodityCommentRequest request);

    /**
     * 删除评论
     *
     * @param itemId
     * @param userId
     */
    @GetMapping("/delete")
    void delete(@RequestParam("itemId") Long itemId, @RequestParam("userId") Long userId);
}
