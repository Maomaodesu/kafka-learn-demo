package cn.j3code.order.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.request.UserCommodityRequest;
import cn.j3code.config.vo.feign.commodity.CommodityVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.order.client.feign
 * @createTime 2023/7/22 - 16:40
 * @description
 */
@FeignClient(value = ServerNameConstants.MERCHANT, path = "/feign/commodity", contextId="CommodityFeignClient")
public interface CommodityFeignClient {

    /**
     * 根据商品id获取商品列表
     *
     * @param ids
     * @return
     */
    @GetMapping("/getCommodityListByIds")
    List<CommodityVO> getCommodityListByIds(@RequestParam("ids") Long[] ids);

    @PostMapping("/addUserCommodityInfo")
    void addUserCommodityInfo(@RequestBody UserCommodityRequest request);
}
