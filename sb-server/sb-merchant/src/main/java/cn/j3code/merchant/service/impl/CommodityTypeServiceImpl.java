package cn.j3code.merchant.service.impl;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.util.SbUtil;
import cn.j3code.merchant.api.v1.vo.CommodityTypeVO;
import cn.j3code.merchant.mapper.CommodityTypeMapper;
import cn.j3code.merchant.po.CommodityType;
import cn.j3code.merchant.service.CommodityTypeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class CommodityTypeServiceImpl extends ServiceImpl<CommodityTypeMapper, CommodityType>
        implements CommodityTypeService {

    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public List<CommodityTypeVO> commodityTypePage(String typeName) {
        if (StringUtils.isBlank(typeName)) {
            Object obj = redisTemplate.opsForValue().get(SbUtil.getCommodityTypeRedisKey());
            if (Objects.nonNull(obj)) {
                return (List<CommodityTypeVO>) obj;
            }
        }

        List<CommodityType> list = getBaseMapper().commodityTypePage(typeName);
        List<CommodityTypeVO> typeVOList = list.stream().map(itme -> {
            CommodityTypeVO vo = new CommodityTypeVO();
            vo.setTypeName(itme.getName());
            return vo;
        }).collect(Collectors.toList());

        if (StringUtils.isBlank(typeName)) {
            redisTemplate.opsForValue().set(SbUtil.getCommodityTypeRedisKey(),
                    typeVOList,
                    ServerNameConstants.COMMODITY_TYPE_KEY_EXPIRED_TIME
            );
        }
        return typeVOList;
    }

    @Override
    public void addType(String type) {
        if (StringUtils.isBlank(type)) {
            return;
        }
        Long count = lambdaQuery()
                .eq(CommodityType::getName, type)
                .count();
        if (count > 0) {
            return;
        }
        CommodityType commodityType = new CommodityType();
        commodityType.setName(type);
        save(commodityType);
    }
}




