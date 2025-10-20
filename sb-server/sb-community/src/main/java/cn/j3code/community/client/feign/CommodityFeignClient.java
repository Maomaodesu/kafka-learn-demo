package cn.j3code.community.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.vo.feign.commodity.CommodityVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author J3
 * @package cn.j3code.community.client.feign
 * @createTime 2023/8/11 - 10:19
 * @description
 */
@FeignClient(value = ServerNameConstants.MERCHANT, path = "/feign/commodity", contextId = "CommodityFeignClient")
public interface CommodityFeignClient {

    /**
     * 感觉商品id，获取信息
     *
     * @param ids
     * @return
     */
    @GetMapping("/getCommodityListByIds")
    List<CommodityVO> getCommodityListByIds(@RequestParam("ids") Long[] ids);
}
