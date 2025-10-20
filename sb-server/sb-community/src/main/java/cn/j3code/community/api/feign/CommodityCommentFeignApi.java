package cn.j3code.community.api.feign;

import cn.j3code.community.service.CommodityCommentService;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.request.AddCommodityCommentRequest;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author J3
 * @package cn.j3code.community.api.feign
 * @createTime 2023/8/7 - 15:54
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/commodityComment")
@AllArgsConstructor
public class CommodityCommentFeignApi {

    private final CommodityCommentService commodityCommentService;

    @PostMapping("/add")
    public void add(@Validated @RequestBody AddCommodityCommentRequest request) {
        commodityCommentService.add(request);
    }

    @GetMapping("/delete")
    public void delete(@RequestParam("itemId") Long itemId, @RequestParam("userId") Long userId){
        commodityCommentService.delete(itemId, userId);
    }

    @GetMapping("/getCommentCount")
    public Integer getCommentCount(@RequestParam("itemId") Long itemId) {
        return commodityCommentService.getCommentCount(itemId);
    }
}
