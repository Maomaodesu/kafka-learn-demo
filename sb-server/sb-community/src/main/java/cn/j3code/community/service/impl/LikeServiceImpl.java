package cn.j3code.community.service.impl;

import cn.j3code.community.api.v1.request.LikeRequest;
import cn.j3code.community.bo.ItemLikeBO;
import cn.j3code.community.mapper.LikeMapper;
import cn.j3code.community.po.Like;
import cn.j3code.community.service.LikeService;
import cn.j3code.config.enums.CommentTypeEnum;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SecurityUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.core.RedisOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.SessionCallback;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class LikeServiceImpl extends ServiceImpl<LikeMapper, Like>
        implements LikeService {

    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public void like(LikeRequest request) {
        redisTemplate.opsForHash().put(
                SbUtil.getItemLikeKey(request.getType().getValue() + ":" + request.getItemId()),
                Objects.requireNonNull(SecurityUtil.getUserId(), "获取登录人信息出错！").toString(),
                request.getLike());
    }

    @Override
    public void saveOrUpdateByDuplicate(List<Like> likeList) {
        getBaseMapper().saveOrUpdateByDuplicate(likeList);
    }

    /**
     * 根据条目id获取用户的点赞状态
     *
     * @param itemIdList
     * @param type       条目类型
     * @return
     */
    @Override
    public Map<Long, Boolean> getItemLikeState(List<Long> itemIdList, CommentTypeEnum type) {
        Map<Long, Boolean> result = new HashMap<>();

        if (Objects.isNull(SecurityUtil.getUserId())) {
            // 未登录：一次性填充 false
            itemIdList.forEach(itemId -> result.put(itemId, Boolean.FALSE));
            return result;
        }

        if (CollectionUtils.isEmpty(itemIdList)) {
            return result;
        }

        // 查看数据库中是否有用户点赞记录
        lambdaQuery()
                .eq(Like::getUserId, SecurityUtil.getUserId())
                .eq(Like::getLike, Boolean.TRUE)
                .in(Like::getItemId, itemIdList)
                .list().forEach(likeObj -> {
                    if (likeObj.getLike()) {
                        result.put(likeObj.getItemId(), Boolean.TRUE);
                    }
                });

        // 查看 redis 用户点赞记录
        List<Object> executePipelined = redisTemplate.executePipelined(new SessionCallback<>() {
            @Override
            public <K, V> Object execute(RedisOperations<K, V> redisOperations) throws DataAccessException {
                for (Long itemId : itemIdList) {
                    String key = SbUtil.getItemLikeKey(type.getValue() + ":" + itemId);
                    redisOperations.opsForHash().get((K) key, SecurityUtil.getUserId().toString());
                }
                return null;
            }
        });

        for (int i = 0; i < itemIdList.size(); i++) {
            if (Objects.nonNull(executePipelined.get(i))) {
                result.put(itemIdList.get(i), (Boolean) executePipelined.get(i));
            }
        }

        return result;
    }

    /**
     * 从 redis 中获取条目的点赞数量
     *
     * @param itemIdList
     * @param type       条目类型
     * @return
     */
    @Override
    public ItemLikeBO getItemLikeCount(List<Long> itemIdList, CommentTypeEnum type, Boolean redisDataRemove) {
        ItemLikeBO itemLikeBO = new ItemLikeBO();
        Map<Long, Integer> result = new HashMap<>();
        itemIdList.forEach(itemId -> result.put(itemId, 0));

        // 批量查看 redis 评论id，的点赞数据
        List<Object> executePipelined = redisTemplate.executePipelined(new SessionCallback<>() {
            @Override
            public <K, V> Object execute(RedisOperations<K, V> redisOperations) throws DataAccessException {
                for (Long itemId : itemIdList) {
                    redisOperations.opsForHash().entries((K) SbUtil.getItemLikeKey(type.getValue() + ":" + itemId));
                }
                return null;
            }
        });

        /**
         * 评论id 对应，用户id 和 点赞状态 的 map
         */
        Map<Long, Map<Long, Boolean>> commentToUserLikeMap = new HashMap<>();
        for (int i = 0; i < itemIdList.size(); i++) {
            if (Objects.isNull(executePipelined.get(i))) {
                continue;
            }
            Long commentId = itemIdList.get(i);
            Map<String, Boolean> likeMap = (Map<String, Boolean>) executePipelined.get(i);

            Map<Long, Boolean> lb = new HashMap<>();
            likeMap.forEach((k, v) -> lb.put(Long.valueOf(k), v));

            commentToUserLikeMap.put(commentId, lb);


            if (redisDataRemove) {
                /**
                 * 这里会有一点点问题，就是如果在获取点赞 与 删除点赞 的时间空隙之间，同一个用户又操作了同一个评论的点赞
                 * 那这将会导致数据丢失
                 * 解决方法：
                 * 1、加锁
                 * 2、改用 MQ 方式
                 */
                // 删除一下 redis 中的 点赞 记录
                redisTemplate.opsForHash().delete(
                        SbUtil.getItemLikeKey(type.getValue() + ":" + commentId),
                        likeMap.keySet().stream().map(Object::toString).toArray(Object[]::new));
            }
        }

        for (int i = 0; i < itemIdList.size(); i++) {
            Map<Long, Boolean> redisUserLikeMap = commentToUserLikeMap.get(itemIdList.get(i));
            if (Objects.nonNull(redisUserLikeMap) && CollectionUtils.isNotEmpty(redisUserLikeMap.keySet())) {
                // 查询数据库中，该评论的点赞记录
                Map<Long, Boolean> dbUserLikeMap = lambdaQuery()
                        .eq(Like::getItemId, itemIdList.get(i))
                        .eq(Like::getLike, Boolean.TRUE)
                        .in(Like::getUserId, redisUserLikeMap.keySet())
                        .list().stream().collect(Collectors.toMap(Like::getUserId, Like::getLike));
                // redis 与 数据库点赞记录 结合
                AtomicInteger redisLikeCount = new AtomicInteger(0);
                for (Map.Entry<Long, Boolean> entry : redisUserLikeMap.entrySet()) {
                    // 数据库存在点赞，redis 取消点赞，那点赞数量减一
                    if (dbUserLikeMap.containsKey(entry.getKey()) && Boolean.FALSE.equals(entry.getValue())) {
                        redisLikeCount.set(redisLikeCount.get() - 1);
                    }
                    // 数据库存在点赞，redis 存在点赞，那 Redis 点赞状态变为 false，不记录总点赞数量中
                    if (dbUserLikeMap.containsKey(entry.getKey()) && Boolean.TRUE.equals(entry.getValue())) {
                        entry.setValue(Boolean.FALSE);
                    }
                }

                redisLikeCount.set(redisLikeCount.get() +
                        Integer.parseInt(redisUserLikeMap.values().stream().filter(like -> like).count() + "")
                );
                result.put(itemIdList.get(i), redisLikeCount.get());
            }
        }

        itemLikeBO.setItemLikeCount(result);
        itemLikeBO.setItemIdToUserLikeMap(commentToUserLikeMap);
        return itemLikeBO;
    }
}




