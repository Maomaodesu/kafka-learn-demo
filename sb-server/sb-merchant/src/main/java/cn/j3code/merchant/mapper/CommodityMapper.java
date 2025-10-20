package cn.j3code.merchant.mapper;

import cn.j3code.config.request.OrderPanelRequest;
import cn.j3code.merchant.api.v1.request.HomeCommodityPageQuery;
import cn.j3code.merchant.api.v1.request.MerchantCommodityPageQuery;
import cn.j3code.merchant.api.v1.vo.HomeCommodityVO;
import cn.j3code.merchant.api.v1.vo.MerchantCommodityVO;
import cn.j3code.merchant.po.Commodity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Entity cn.j3code.merchant.po.Commodity
 */
public interface CommodityMapper extends BaseMapper<Commodity> {

    IPage<HomeCommodityVO> homeCommodityPage(@Param("page") Page<Commodity> page, @Param("query") HomeCommodityPageQuery query);

    IPage<MerchantCommodityVO> merchantCommodityPage(@Param("page") Page<Commodity> page, @Param("query") MerchantCommodityPageQuery query);

    IPage<Long> homeCommodity40PageIds(@Param("page") Page<Commodity> commodityPage, @Param("query") HomeCommodityPageQuery query);

    List<HomeCommodityVO> homeCommodityByIds(@Param("query") HomeCommodityPageQuery query);

    Integer getForSaleCommodityNumber(@Param("request") OrderPanelRequest request);

    Integer getCommodityLookNumber(@Param("request") OrderPanelRequest request);
}




