package cn.j3code.community.service;

import cn.j3code.community.api.v1.request.LikeRequest;
import cn.j3code.community.bo.ItemLikeBO;
import cn.j3code.community.po.Like;
import cn.j3code.config.enums.CommentTypeEnum;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 *
 */
public interface LikeService extends IService<Like> {

    void like(LikeRequest request);

    void saveOrUpdateByDuplicate(List<Like> likeList);

    Map<Long, Boolean> getItemLikeState(List<Long> itemIdList, CommentTypeEnum type);

    /**
     *
     * @param itemIdList 条目id集合
     * @param type 条目的数据类型
     * @param redisDataRemove 统计完后，是否移除redis中的数据
     * @return
     */
    ItemLikeBO getItemLikeCount(List<Long> itemIdList, CommentTypeEnum type, Boolean redisDataRemove);
}
