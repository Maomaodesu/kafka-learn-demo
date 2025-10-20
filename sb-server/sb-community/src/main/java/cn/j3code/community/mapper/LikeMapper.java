package cn.j3code.community.mapper;

import cn.j3code.community.po.Like;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Entity cn.j3code.community.po.Like
 */
public interface LikeMapper extends BaseMapper<Like> {

    void saveOrUpdateByDuplicate(@Param("list") List<Like> likeList);
}




