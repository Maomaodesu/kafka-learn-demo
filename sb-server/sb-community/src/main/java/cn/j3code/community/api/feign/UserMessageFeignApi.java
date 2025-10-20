package cn.j3code.community.api.feign;

import cn.j3code.community.service.UserMessageService;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.vo.feign.community.UserMessageVO;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.api.feign
 * @createTime 2023/8/24 - 21:22
 * @description
 */
@RestController
@RequestMapping(UrlPrefixConstants.FEIGN + "/userMessage")
@AllArgsConstructor
public class UserMessageFeignApi {

    private final UserMessageService userMessageService;

    @PostMapping("/handleLikeMessage")
    public List<UserMessageVO> handleLikeMessage(@RequestBody List<UserMessageVO> request) {
        return userMessageService.handleLikeMessage(request);
    }

}
