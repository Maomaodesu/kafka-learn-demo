package cn.j3code.merchant.mapper;

import cn.j3code.merchant.po.CommodityType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Entity cn.j3code.merchant.po.CommodityType
 */
public interface CommodityTypeMapper extends BaseMapper<CommodityType> {

    List<CommodityType> commodityTypePage(@Param("typeName") String typeName);
}




