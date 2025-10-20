package cn.j3code.config.vo.feign.community;

import cn.j3code.config.enums.UserCenterServiceMessageTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author J3
 * @package cn.j3code.user.api.v1.vo
 * @createTime 2023/8/24 - 15:18
 * @description
 */
@Data
public class UserMessageVO {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 用户id
     */
    private Long fromUserId;

    /**
     * 用户id
     */
    private Long toUserId;
    /**
     * 头像
     */
    private String avatarUrl;

    /**
     * 昵称
     */
    private String nickName;

    /**
     * 帖子id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long postId;

    /**
     * 业务数据id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long itemId;

    /**
     * 业务数据类型
     */
    private UserCenterServiceMessageTypeEnum serviceMessageType;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 用户最新读取位置ID
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long readPositionId;

    private LocalDateTime createTime;
}
