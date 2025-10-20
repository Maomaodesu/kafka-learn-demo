package cn.j3code.merchant.api.v1.controller;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.merchant.api.v1.request.CommodityAddRequest;
import cn.j3code.merchant.api.v1.request.HomeCommodityPageQuery;
import cn.j3code.merchant.api.v1.request.MerchantCommodityPageQuery;
import cn.j3code.merchant.api.v1.vo.*;
import cn.j3code.merchant.service.CommodityService;
import cn.j3code.merchant.util.MerchantSecurityUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

/**
 * @author J3
 * @folder 用户端/商品管理
 * @package cn.j3code.merchant.api.v1.controller
 * @createTime 2023/7/13 - 16:08
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.WEB_V1 + "/commodity")
public class CommodityController {

    private final CommodityService commodityService;

    /**
     * 平台首页商品列表
     * 获取非删除非下架商品
     *
     * @param query
     * @return
     */
    @PostMapping("/homeCommodityPage")
    public HomeCommodityPageInfoVO homeCommodityPage(@RequestBody HomeCommodityPageQuery query) {
        return commodityService.homeCommodityPage(query);
    }

    /**
     * 首页获取商品详情
     *
     * @param id 商品id
     * @return
     */
    @GetMapping("/homeCommodityInfo")
    public HomeCommodityInfoVO homeCommodityInfo(@RequestParam("id") Long id) {
        return commodityService.homeCommodityInfo(id);
    }

    /**
     * 查看商品内容
     *
     * @param id
     * @return
     */
    @GetMapping("/lookCommodityContent")
    public LookCommodityContentVO lookCommodityContent(@RequestParam("id") Long id) {
        return commodityService.lookCommodityContent(id);
    }

    /**
     * 商户首页商品列表
     * 获取当前商户角色的非删除的商品
     *
     * @param query
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<MerchantCommodityVO>}
     * @return
     */
    @GetMapping("/merchantCommodityPage")
    public IPage<MerchantCommodityVO> merchantCommodityPage(MerchantCommodityPageQuery query) {
        // 只查找对应商品
        query.setMerchantId(Objects.requireNonNull(MerchantSecurityUtil.getMerchantId(), "数据出错！"));
        return commodityService.merchantCommodityPage(query);
    }

    /**
     * 商户首页获取商品详情(编辑用)
     * @param id
     * @return
     */
    @GetMapping("/merchantCommodityInfo")
    public MerchantCommodityVO merchantCommodityInfo(@RequestParam("id") Long id) {
        // 只查找对应商品
        return commodityService.merchantCommodityInfo(id, MerchantSecurityUtil.getMerchantId());
    }

    /**
     * 保存或修改商品
     *
     * @param request 商品信息
     */
    @PostMapping("/saveOrUpdate")
    public void saveOrUpdate(@Validated @RequestBody CommodityAddRequest request) {
        commodityService.saveOrUpdate(request);
    }

    /**
     * 下架
     *
     * @param id
     * @param delist false：上架，true：下架
     */
    @GetMapping("/delist")
    public void delist(@RequestParam("id") Long id, @RequestParam("delist") Boolean delist) {
        commodityService.delist(id, delist);
    }

    /**
     * 删除商品
     *
     * @param id
     */
    @GetMapping("/delete")
    public void delete(@RequestParam("id") Long id) {
        commodityService.delete(id);
    }
}
