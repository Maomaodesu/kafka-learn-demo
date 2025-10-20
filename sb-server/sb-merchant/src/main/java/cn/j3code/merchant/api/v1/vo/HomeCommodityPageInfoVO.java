package cn.j3code.merchant.api.v1.vo;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.Data;

import java.util.List;

/**
 * @author J3
 * @package cn.j3code.merchant.api.v1.vo
 * @createTime 2023/8/30 - 16:04
 * @description
 */
@Data
public class HomeCommodityPageInfoVO {

    /**
     * 分页数据
     */
    private IPage<HomeCommodityVO> page;

    /**
     * 40 页所有id
     */
    private List<Long> idsBy40;
}
