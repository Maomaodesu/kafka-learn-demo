package cn.j3code.feigncode.support.wx.response;

import cn.j3code.feigncode.support.wx.Response;
import lombok.Data;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.feigncode.support.wx.response
 * @createTime 2023/6/11 - 10:54
 * @description
 */
@Data
public class GetTokenResponse extends Response {
    private String access_token;
    private Integer expires_in;
}
