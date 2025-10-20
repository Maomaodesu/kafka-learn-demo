package cn.j3code.feignapi.request;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author J3
 * @package com.nchuatuo.scfeignapi.request
 * @createTime 2023/6/6 - 16:46
 * @description
 */
@Accessors(chain = true)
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

}
