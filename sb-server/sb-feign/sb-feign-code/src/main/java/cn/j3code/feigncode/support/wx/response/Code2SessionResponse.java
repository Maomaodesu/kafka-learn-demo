package cn.j3code.feigncode.support.wx.response;

import cn.j3code.feigncode.support.wx.Response;
import lombok.Data;

/**
 * @author J3
 * @package com.nchuatuo.scfeigncode.support.wx.response
 * @createTime 2023/5/26 - 12:16
 * @description
 */
@Data
public class Code2SessionResponse extends Response {
    /**
     * 用户唯一标识
     */
    private String openid;
    /**
     * 会话密钥
     */
    private String sessionKey;
    /**
     * 用户在开放平台的唯一标识符，若当前小程序已绑定到微信开放平台帐号下会返回
     */
    private String unionid;
}
