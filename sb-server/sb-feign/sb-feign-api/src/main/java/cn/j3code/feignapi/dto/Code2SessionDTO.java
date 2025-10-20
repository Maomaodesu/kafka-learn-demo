package cn.j3code.feignapi.dto;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author J3
 * @package com.nchuatuo.scfeignapi.dto
 * @createTime 2023/6/6 - 16:47
 * @description
 */
@Accessors(chain = true)
@Data
public class Code2SessionDTO {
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
