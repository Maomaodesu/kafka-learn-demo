package cn.j3code.community.mapper;

import cn.j3code.community.po.UserFollower;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author J3code
 * @description 针对表【sb_user_follower】的数据库操作Mapper
 * @createDate 2023-09-03 11:29:04
 * @Entity cn.j3code.community.po.UserFollower
 */
public interface UserFollowerMapper extends BaseMapper<UserFollower> {

    void follower(@Param("follower") UserFollower follower);
}




