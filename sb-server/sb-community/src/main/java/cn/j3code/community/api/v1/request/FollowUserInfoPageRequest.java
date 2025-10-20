package cn.j3code.community.api.v1.request;

import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author J3
 * @package cn.j3code.community.api.v1.request
 * @createTime 2023/9/4 - 14:53
 * @description
 */
@Data
public class FollowUserInfoPageRequest extends QueryPage {
    @NotNull(message = "用户id不为空")
    public Long userId;
}
