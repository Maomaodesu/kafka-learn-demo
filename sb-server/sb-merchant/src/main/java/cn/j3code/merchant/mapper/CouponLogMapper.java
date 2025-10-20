package cn.j3code.merchant.mapper;

import cn.j3code.merchant.api.v1.request.MeCouponLogPageQuery;
import cn.j3code.merchant.api.v1.vo.CouponLogVO;
import cn.j3code.merchant.po.CouponLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

/**
 * @Entity cn.j3code.merchant.po.CouponLog
 */
public interface CouponLogMapper extends BaseMapper<CouponLog> {

    IPage<CouponLogVO> mePage(@Param("page") Page<CouponLogVO> page, @Param("query") MeCouponLogPageQuery query);
}




