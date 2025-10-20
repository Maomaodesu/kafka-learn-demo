package cn.j3code.feigncode.support.wx.request;

import lombok.Data;

/**
 * @author J3
 * @package com.nchuatuo.scfeigncode.support.wx.request
 * @createTime 2023/5/26 - 12:07
 * @description
 */
@Data
public class Code2SessionRequest {

    /**
     * 小程序 appId
     */
    private String appid;

    /**
     * 小程序 appSecret
     */
    private String secret;

    /**
     * 登录时获取的 code，可通过wx.login获取
     */
    private String jsCode;

    /**
     * 授权类型，此处只需填写 authorization_code
     */
    private String grantType;

}
