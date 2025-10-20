package cn.j3code.user.client.feign;

import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author J3
 * @package cn.j3code.user.client.feign
 * @createTime 2023/8/3 - 10:52
 * @description
 */
@FeignClient(value = ServerNameConstants.COMMUNITY, path = "/feign/userMessage", contextId = "UserMessageFeignClient")
public interface UserMessageFeignClient {

    @PostMapping("/handleLikeMessage")
    List<UserMessageVO> handleLikeMessage(@RequestBody List<UserMessageVO> request);
}
