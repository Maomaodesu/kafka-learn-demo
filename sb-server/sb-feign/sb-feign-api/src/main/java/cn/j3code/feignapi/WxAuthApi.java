package cn.j3code.feignapi;

import cn.j3code.feignapi.dto.Code2SessionDTO;
import cn.j3code.feignapi.dto.GetTokenDTO;
import cn.j3code.feignapi.dto.WxCodeDTO;
import cn.j3code.feignapi.request.Code2SessionRequest;
import cn.j3code.feignapi.request.GetTokenRequest;
import cn.j3code.feignapi.request.GetWxCodeRequest;

/**
 * http第三方调用接口：微信认证相关
 * @author J3
 * @package com.nchuatuo.scfeignapi
 * @createTime 2023/5/25 - 17:23
 * @description
 */
public interface WxAuthApi {
    Code2SessionDTO code2Session(Code2SessionRequest request);

    GetTokenDTO getToken(GetTokenRequest request);

    WxCodeDTO getWxCode(GetWxCodeRequest request);
}
