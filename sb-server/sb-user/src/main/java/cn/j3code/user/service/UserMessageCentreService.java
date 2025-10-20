package cn.j3code.user.service;

import cn.j3code.user.api.v1.request.UserMessagePageRequest;
import cn.j3code.user.api.v1.vo.MessageStatisticsVO;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * @author J3
 * @package cn.j3code.user.service
 * @createTime 2023/8/24 - 14:25
 * @description
 */
public interface UserMessageCentreService {
    MessageStatisticsVO messageStatistics();

    IPage<UserMessageVO> page(UserMessagePageRequest request);
}
