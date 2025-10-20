package cn.j3code.merchant.service;

import cn.j3code.merchant.api.v1.vo.CommodityTypeVO;
import cn.j3code.merchant.po.CommodityType;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 *
 */
public interface CommodityTypeService extends IService<CommodityType> {

    List<CommodityTypeVO> commodityTypePage(String typeName);

    void addType(String type);
}
