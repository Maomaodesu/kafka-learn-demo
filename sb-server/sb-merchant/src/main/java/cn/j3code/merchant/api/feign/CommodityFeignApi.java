package cn.j3code.merchant.api.feign;

import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.vo.feign.commodity.CommodityVO;
import cn.j3code.config.request.UserCommodityRequest;
import cn.j3code.merchant.service.CommodityService;
import cn.j3code.merchant.service.UserCommodityService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.merchant.api.feign
 * @createTime 2023/7/22 - 16:28
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/commodity")
@AllArgsConstructor
public class CommodityFeignApi {

    private final CommodityService commodityService;
    private final UserCommodityService userCommodityService;

    @GetMapping("/getCommodityListByIds")
    public List<CommodityVO> getCommodityListByIds(@RequestParam("ids") Long[] ids) {
        return commodityService.getCommodityListByIds(ids);
    }

    @PostMapping("/addUserCommodityInfo")
    public void addUserCommodityInfo(@RequestBody UserCommodityRequest request) {
        userCommodityService.addUserCommodityInfo(request);
    }
}
