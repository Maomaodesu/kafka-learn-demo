package cn.j3code.order.mapper;

import cn.j3code.order.api.v1.request.OrderPageQuery;
import cn.j3code.order.api.v1.vo.MerchantOrderVO;
import cn.j3code.order.api.v1.vo.UserOrderVO;
import cn.j3code.order.po.CommodityOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

/**
* @author J3code
* @description 针对表【sb_commodity_order】的数据库操作Mapper
* @createDate 2023-07-22 16:19:11
* @Entity cn.j3code.order.po.CommodityOrder
*/
public interface CommodityOrderMapper extends BaseMapper<CommodityOrder> {

    IPage<UserOrderVO> userOrderPage(@Param("page") Page<CommodityOrder> commodityOrderPage, @Param("query") OrderPageQuery query);

    IPage<MerchantOrderVO> merchantOrderPage(@Param("page") Page<CommodityOrder> commodityOrderPage, @Param("query") OrderPageQuery query);
}




