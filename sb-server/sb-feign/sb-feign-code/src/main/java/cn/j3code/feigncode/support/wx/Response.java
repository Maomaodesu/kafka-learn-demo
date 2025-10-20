package cn.j3code.feigncode.support.wx;

import lombok.Data;

/**
 * @author J3
 * @package com.nchuatuo.scfeigncode.support.wx
 * @createTime 2023/5/26 - 12:19
 * @description
 */
@Data
public class Response {
    /**
     * 错误码
     */
    private Long errcode;
    /**
     * 错误信息
     */
    private String errmsg;
}
