package cn.j3code.community.bo;

import lombok.Data;

import java.util.Map;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.bo
 * @createTime 2023/8/16 - 23:51
 * @description
 */
@Data
public class ItemLikeBO {

    /**
     * itemId 对应 redis 与 数据库的交集点赞数量
     */
    private Map<Long, Integer> itemLikeCount;

    /**
     * itemId 对应 用户id 及 点赞状态 集合
     */
    private Map<Long, Map<Long, Boolean>> itemIdToUserLikeMap;
}
