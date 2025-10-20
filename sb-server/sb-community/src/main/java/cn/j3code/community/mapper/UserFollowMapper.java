package cn.j3code.community.mapper;

import cn.j3code.community.po.UserFollow;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author J3code
* @description 针对表【sb_user_follow】的数据库操作Mapper
* @createDate 2023-09-03 11:28:47
* @Entity cn.j3code.community.po.UserFollow
*/
public interface UserFollowMapper extends BaseMapper<UserFollow> {

    void follow(@Param("follow") UserFollow follow);

    List<Long> userFollowInfo(@Param("id") Long id, @Param("userId") Long userId);
}




