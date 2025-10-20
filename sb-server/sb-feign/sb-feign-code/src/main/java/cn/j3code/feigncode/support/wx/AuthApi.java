package cn.j3code.feigncode.support.wx;

import cn.j3code.feigncode.support.wx.request.Code2SessionRequest;
import cn.j3code.feigncode.support.wx.request.WxCodeRequest;
import cn.j3code.feigncode.support.wx.response.Code2SessionResponse;
import cn.j3code.feigncode.support.wx.response.GetTokenResponse;
import cn.j3code.feigncode.support.wx.response.WxCodeResponse;
import feign.Headers;
import feign.Param;
import feign.RequestLine;

/**
 * @author J3
 * @package com.nchuatuo.scfeigncode.support.wx
 * @createTime 2023/5/26 - 12:04
 * @description
 */
public interface AuthApi {

    String URL = "https://api.weixin.qq.com";

    @RequestLine("GET /sns/jscode2session")
    Code2SessionResponse code2Session(Code2SessionRequest request);

    @Headers("Content-Type: application/json")
    @RequestLine("GET /cgi-bin/token?grant_type=client_credential&appid={appid}&secret={secret}")
    GetTokenResponse getToken(@Param("appid") String appid, @Param("secret") String secret);

    @RequestLine("POST /wxa/getwxacodeunlimit?access_token={token}")
    WxCodeResponse getwxacodeunlimit(@Param("token") String token, WxCodeRequest request);
}
