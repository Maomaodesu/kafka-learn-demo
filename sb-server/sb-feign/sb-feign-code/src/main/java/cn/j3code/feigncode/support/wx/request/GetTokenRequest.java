package cn.j3code.feigncode.support.wx.request;

import lombok.Data;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.feigncode.support.wx.request
 * @createTime 2023/6/11 - 10:53
 * @description
 */
@Data
public class GetTokenRequest {
    private String grantType;
    private String appid;
    private String secret;
}
