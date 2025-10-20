package cn.j3code.community.service;

import cn.j3code.config.vo.feign.community.UserMessageVO;

import java.util.List;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.service
 * @createTime 2023/8/24 - 21:26
 * @description
 */
public interface UserMessageService {
    List<UserMessageVO> handleLikeMessage(List<UserMessageVO> request);
}
