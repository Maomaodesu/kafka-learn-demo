package cn.j3code.merchant.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.merchant.api.v1.vo.CommodityTypeVO;
import cn.j3code.merchant.service.CommodityTypeService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author J3
 * @folder 用户端/商品类型管理
 * @package cn.j3code.merchant.api.v1.controller
 * @createTime 2023/8/1 - 15:49
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/commodityType")
public class CommodityTypeController {

    private final CommodityTypeService commodityTypeService;

    @GetMapping("/commodityTypePage")
    public List<CommodityTypeVO> commodityTypePage(@RequestParam(value = "typeName", required = false) String typeName) {
        return commodityTypeService.commodityTypePage(typeName);
    }

}
