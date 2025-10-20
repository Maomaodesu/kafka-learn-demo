package cn.j3code.config.dto.mq;

import cn.j3code.config.enums.UserCenterMessageTypeEnum;
import cn.j3code.config.enums.UserCenterServiceMessageTypeEnum;
import lombok.Data;

/**
 * @author J3
 * @package cn.j3code.config.dto.mq
 * @createTime 2023/8/23 - 16:36
 * @description
 */
@Data
public class LikeAndCommentMessageDTO {

    /**
     * 该消息的唯一id
     * 业务方可以不设置，如果为空，代码会自动填充
     */
    private String uuid;

    /**
     * 消息类型
     */
    private UserCenterMessageTypeEnum messageType;

    /**
     * 冗余一个帖子id进来
     */
    private Long postId;

    /**
     * 业务数据id
     */
    private Long itemId;

    /**
     * 如果是评论消息，这个内容就是评论的内容
     */
    private String content;

    /**
     * 业务数据类型
     */
    private UserCenterServiceMessageTypeEnum serviceMessageType;

    /**
     * 发起方的用户ID
     */
    private Long fromUserId;

    /**
     * 接收方的用户ID
     */
    private Long toUserId;


    /*
    例子：
    用户 A 发表了一个帖子，B 对这个帖子进行了点赞，那这个实体如下：
    messageType = UserCenterMessageTypeEnum.LIKE
    itemId = 帖子ID（对评论进行点赞，就是评论id，对评论进行回复，就是刚刚评论的id）
    serviceMessageType = UserCenterServiceMessageTypeEnum.POST（这个就是说明 itemId 的 ID 是归于那个业务的，方便后续查询业务数据）
    fromUserId = 用户B的ID
    toUserId = 用户 A 的ID
     */
}
