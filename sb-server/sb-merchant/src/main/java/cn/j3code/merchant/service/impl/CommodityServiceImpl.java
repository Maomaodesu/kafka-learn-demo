package cn.j3code.merchant.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.j3code.common.lock.DistributedLockTemplate;
import cn.j3code.common.pay.ali.AliPay;
import cn.j3code.common.pay.ali.MyAliPayConfig;
import cn.j3code.config.enums.MerchantStatusEnum;
import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.request.OrderPanelRequest;
import cn.j3code.config.util.MyTransactionTemplate;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.vo.feign.commodity.CommodityVO;
import cn.j3code.merchant.api.v1.request.CommodityAddRequest;
import cn.j3code.merchant.api.v1.request.HomeCommodityPageQuery;
import cn.j3code.merchant.api.v1.request.MerchantCommodityPageQuery;
import cn.j3code.merchant.api.v1.vo.*;
import cn.j3code.merchant.client.feign.CommodityCommentClient;
import cn.j3code.merchant.converter.CommodityConverter;
import cn.j3code.merchant.converter.MerchantConverter;
import cn.j3code.merchant.mapper.CommodityMapper;
import cn.j3code.merchant.po.AliPayConfig;
import cn.j3code.merchant.po.Commodity;
import cn.j3code.merchant.po.Merchant;
import cn.j3code.merchant.po.UserCommodity;
import cn.j3code.merchant.service.*;
import cn.j3code.merchant.util.MerchantSecurityUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.context.ApplicationContext;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class CommodityServiceImpl extends ServiceImpl<CommodityMapper, Commodity>
        implements CommodityService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final AliPayConfigService aliPayConfigService;
    private final AliPay aliPay;
    private final MyAliPayConfig myAliPayConfig;
    private final CommodityConverter commodityConverter;
    private final CommodityOrderService commodityOrderService;
    private final TransactionTemplate transactionTemplate;
    private final ApplicationContext applicationContext;
    private final DistributedLockTemplate distributedLockTemplate;
    private final UserCommodityService userCommodityService;
    private final CommodityTypeService commodityTypeService;
    private final MerchantService merchantService;
    private final MerchantConverter merchantConverter;
    private final CommodityCommentClient commodityCommentClient;

    @Override
    public HomeCommodityPageInfoVO homeCommodityPage(HomeCommodityPageQuery query) {
        // 结果对象
        HomeCommodityPageInfoVO homeInfoVO = new HomeCommodityPageInfoVO();
        homeInfoVO.setPage(new Page<>());
        homeInfoVO.setIdsBy40(query.getIdsBy40());

        // 排序手段
        Page<Commodity> commodityPage = new Page<>(query.getCurrent(), query.getSize());
        commodityPage.addOrder(new OrderItem(SbUtil.xXTox_x(query.getColumn()), query.isAsc()));

        if (query.getCurrent() == 1) {
            // 第一页数据，向后缓存 40 页数据的id，后续分页范围在 1 - 40 页内都从这里出数据
            commodityPage.setSize(query.getSize() * 40);
            IPage<Long> pageIds = getBaseMapper().homeCommodity40PageIds(commodityPage, query);
            List<Long> ids = pageIds.getRecords();
            if (CollectionUtils.isEmpty(ids)) {
                return homeInfoVO;
            }
            query.setIdsBy40(ids);
            homeInfoVO.setIdsBy40(ids);
        }

        // 还原分页大小
        commodityPage.setSize(query.getSize());
        IPage<HomeCommodityVO> page = null;
        if (query.getCurrent() <= 40) {
            // 分页大小在 40 以内，根据 前端传过来的 id列表 进行查询（定格用户的查询，不至于出现分页重复数据）

            // 分割查询 id 集合
            List<List<Long>> split = CollUtil.split(query.getIdsBy40(), query.getSize().intValue());
            int index = (int) (query.getCurrent() - 1);
            if (query.getCurrent() > split.size()) {
                // 没数据了，结束
                return homeInfoVO;
            }
            query.setDataIds(split.get(index));

            page = new Page<>(query.getCurrent(), query.getSize());
            page.setRecords(getBaseMapper().homeCommodityByIds(query));
        }else {
            // 40 页以外数据，没办法了，直接查数据库，可能会有出现重复数据（商户一边加数据，用户一边分页查数据）
            page = getBaseMapper().homeCommodityPage(commodityPage, query);
        }

        // 回填一下 redis 中的商品浏览量
        fillViews(page.getRecords());

        homeInfoVO.setPage(page);
        return homeInfoVO;
    }

    private void fillViews(List<HomeCommodityVO> commodityList) {
        // 空则不处理
        if (CollectionUtils.isEmpty(commodityList)) {
            return;
        }
        for (HomeCommodityVO commodityVO : commodityList) {
            // 存在 key 则补充浏览量
            if (Boolean.TRUE.equals(redisTemplate.hasKey(SbUtil.getCommodityViewsKey(commodityVO.getId())))) {
                Long size = redisTemplate.opsForHyperLogLog().size(SbUtil.getCommodityViewsKey(commodityVO.getId()));
                commodityVO.setViews(commodityVO.getViews() + size.intValue());
            }
        }
    }

    @Override
    public IPage<MerchantCommodityVO> merchantCommodityPage(MerchantCommodityPageQuery query) {
        Page<Commodity> commodityPage = new Page<>(query.getCurrent(), query.getSize());
        commodityPage.addOrder(new OrderItem(SbUtil.xXTox_x(query.getColumn()), query.isAsc()));
        return getBaseMapper().merchantCommodityPage(commodityPage, query);
    }

    @Override
    public HomeCommodityInfoVO homeCommodityInfo(Long id) {
        // 商品信息
        Commodity commodity = Objects.requireNonNull(getById(id), SysExceptionEnum.NOT_DATA_ERROR.getDescription());
        // 商户信息
        Merchant merchant = merchantService.getById(commodity.getMerchantId());

        if (Boolean.FALSE.equals(MerchantStatusEnum.VALIDITY.equals(merchant.getStatus()))) {
            throw new SysException("该商品的店铺状态异常！");
        }

        HomeCommodityInfoVO infoVO = new HomeCommodityInfoVO();
        // 用户是否已经购买
        if (Objects.nonNull(SecurityUtil.getUserId())) {
            Long count = userCommodityService.lambdaQuery()
                    .eq(UserCommodity::getUserId, SecurityUtil.getUserId())
                    .eq(UserCommodity::getMerchantId, merchant.getId())
                    .eq(UserCommodity::getCommodityId, id)
                    .count();
            if (count > 0) {
                // 已购买
                infoVO.setPay(Boolean.TRUE);
            }
        }

        // 当前登录人是本商品的商户（也即，商品发布者），直接默认已购买
        if (Objects.nonNull(MerchantSecurityUtil.getMerchantId()) &&
                commodity.getMerchantId().equals(MerchantSecurityUtil.getMerchantId())) {
            // 已购买
            infoVO.setPay(Boolean.TRUE);
        }

        if (commodity.getCharge() && Boolean.FALSE.equals(infoVO.getPay())) {
            // 收费 且 未支付
            // 把最重要的内容去掉，只有通过查看按钮才肯看到内容
            commodity.setContent(null);
        }
        infoVO.setCommodity(commodity);
        infoVO.setHomeMerchantVO(merchantConverter.converterToHome(merchant));

        // 添加商品浏览量
        addViews(commodity.getId());
        // 设置商品评论数量
        infoVO.setCommentCount(commodityCommentClient.getCommentCount(infoVO.getCommodity().getId()));
        return infoVO;
    }

    private void addViews(Long commodityId) {
        // 获取 ip 和生成 key
        String ip = SecurityUtil.getIp();
        String key = SbUtil.getCommodityViewsKey(commodityId);

        redisTemplate.opsForHyperLogLog().add(key, ip);
    }

    @Override
    public void saveOrUpdate(CommodityAddRequest request) {
        // 检查一下，商户是否设置了支付相关配置
        if (aliPayConfigService.lambdaQuery()
                .eq(AliPayConfig::getMerchantId, MerchantSecurityUtil.getMerchantId())
                .count() <= 0) {
            throw new SysException("请先设置支付相关配置！");
        }

        Commodity commodity = commodityConverter.converter(request);
        if (commodity.getCharge() &&
                (Objects.isNull(commodity.getPrice()) ||
                        commodity.getPrice().compareTo(new BigDecimal("0")) <= 0)) {
            throw new SysException("收费商品价格必须大于 0");
        }

        if (Boolean.FALSE.equals(commodity.getCharge())) {
            // 免费商品，价格未 0
            commodity.setPrice(new BigDecimal("0"));
        }

        if (Objects.isNull(commodity.getId())) {
            // 保存

            // 设置商品的商户id
            commodity.setMerchantId(MerchantSecurityUtil.getMerchantId());
            save(commodity);
        }
        // 修改
        updateById(commodity);

        commodityTypeService.addType(commodity.getType());
    }

    @Override
    public void delist(Long id, Boolean delist) {
        boolean update = lambdaUpdate()
                .set(Commodity::getDelist, delist)
                .eq(Commodity::getMerchantId, MerchantSecurityUtil.getMerchantId())
                .eq(Commodity::getId, id)
                .update();

        if (!update) {
            throw new SysException(SysExceptionEnum.UPDATE_ERROR);
        }
    }

    @Override
    public void delete(Long id) {
        boolean update = lambdaUpdate()
                .set(Commodity::getDelete, Boolean.TRUE)
                .eq(Commodity::getMerchantId, MerchantSecurityUtil.getMerchantId())
                .eq(Commodity::getId, id)
                .update();

        if (!update) {
            throw new SysException(SysExceptionEnum.UPDATE_ERROR);
        }
    }

    @Override
    public void fillCommodityViews() {
        // 获取所有浏览量 key
        Set<String> keys = redisTemplate.keys(SbUtil.getCommodityViewsKey(null) + "*");
        if (CollectionUtils.isEmpty(keys)) {
            return;
        }
        // key 和 浏览量 ，一一对应
        Map<String, Long> viewMap = keys.stream().collect(Collectors
                .toMap(key -> key, value -> redisTemplate.opsForHyperLogLog().size(value)));

        List<Commodity> updateCommodityList = viewMap.entrySet().stream().map(entry -> {
            Commodity commodity = new Commodity();
            // 分解 key，取出 id
            commodity.setId(Long.parseLong(entry.getKey().substring(entry.getKey().lastIndexOf(":") + 1)));
            commodity.setViews(entry.getValue().intValue());
            return commodity;
        }).collect(Collectors.toList());

        // 获取数据库中的原始浏览量
        Map<Long, Integer> commodityIdToViewMap = lambdaQuery().in(Commodity::getId, updateCommodityList.stream().map(Commodity::getId).collect(Collectors.toList()))
                .list().stream().collect(Collectors.toMap(Commodity::getId, Commodity::getViews));

        // redis + MySQL 等于 总浏览量
        updateCommodityList.forEach(item -> item.setViews(commodityIdToViewMap.get(item.getId()) + item.getViews()));

        /**
         * 在一个事务中执行修改 MySQL 和 删除 Redis 操作
         */
        MyTransactionTemplate.execute(transactionTemplate, accept -> {
            // 分割集合，每次批量更新 100 条数据
            CollUtil.split(updateCommodityList, 100).forEach(list -> {
                // 批量修改
                updateBatchById(list);
            });

            // 移除 redis key
            redisTemplate.delete(keys);
        }, "同步浏览量失败！");
    }

    @Override
    public LookCommodityContentVO lookCommodityContent(Long id) {
        Commodity commodity = getById(id);
        if (Objects.isNull(commodity)) {
            throw new SysException(SysExceptionEnum.NOT_DATA_ERROR);
        }

        // 免费商品，直接返回内容出去
        if (Boolean.FALSE.equals(commodity.getCharge())) {
            return new LookCommodityContentVO()
                    .setContent(commodity.getContent())
                    .setPay(Boolean.TRUE);

        }

        // 本商户角色，可直接查看商品内容
        if (Objects.nonNull(MerchantSecurityUtil.getMerchantId())
                && MerchantSecurityUtil.getMerchantId().equals(commodity.getMerchantId())) {
            return new LookCommodityContentVO()
                    .setContent(commodity.getContent())
                    .setPay(Boolean.TRUE);
        }

        // 是否购买过商品
        Long count = userCommodityService.lambdaQuery()
                .eq(UserCommodity::getUserId, SecurityUtil.getUserId())
                .eq(UserCommodity::getCommodityId, commodity.getId())
                .eq(UserCommodity::getMerchantId, commodity.getMerchantId())
                .count();
        if (count <= 0) {
            return new LookCommodityContentVO()
                    .setContent("付费商品，请支付后查看！")
                    .setPay(Boolean.FALSE);
        }

        return new LookCommodityContentVO()
                .setContent(commodity.getContent())
                .setPay(Boolean.TRUE);
    }

    @Override
    public List<CommodityVO> getCommodityListByIds(Long[] ids) {
        List<Commodity> commodityList = lambdaQuery().in(Commodity::getId, List.of(ids))
                .list();
        if (CollectionUtils.isEmpty(commodityList)) {
            return new ArrayList<>();
        }
        return commodityConverter.converterToFeignVO(commodityList);
    }

    @Override
    public MerchantCommodityVO merchantCommodityInfo(Long id, Long merchantId) {
        Commodity commodity = lambdaQuery().eq(Commodity::getId, id)
                .eq(Commodity::getMerchantId, merchantId)
                .one();
        return commodityConverter.converterMerchantVO(commodity);
    }

    @Override
    public Integer getForSaleCommodityNumber(OrderPanelRequest request) {
        return getBaseMapper().getForSaleCommodityNumber(request);
    }

    @Override
    public Integer getCommodityLookNumber(OrderPanelRequest request) {
        return getBaseMapper().getCommodityLookNumber(request);
    }
}




