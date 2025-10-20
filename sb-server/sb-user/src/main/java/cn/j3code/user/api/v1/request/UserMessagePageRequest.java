package cn.j3code.user.api.v1.request;

import cn.j3code.config.enums.UserCenterMessageTypeEnum;
import cn.j3code.config.vo.query.QueryPage;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.user.api.v1.request
 * @createTime 2023/8/24 - 15:25
 * @description
 */
@Data
public class UserMessagePageRequest extends QueryPage {
    /**
     * 消息类型
     */
    private UserCenterMessageTypeEnum messageType;

    private Integer messageTypeValue;

    /**
     * 登录人id
     * 代码自动填充，不用传入
     */
    private Long userId;
}
