package cn.j3code.feigncode.facade.impl;

import cn.j3code.config.exception.SysException;
import cn.j3code.feignapi.WxAuthApi;
import cn.j3code.feignapi.dto.Code2SessionDTO;
import cn.j3code.feignapi.dto.GetTokenDTO;
import cn.j3code.feignapi.dto.WxCodeDTO;
import cn.j3code.feignapi.request.GetTokenRequest;
import cn.j3code.feignapi.request.GetWxCodeRequest;
import cn.j3code.feigncode.support.DefaultApiFactory;
import cn.j3code.feigncode.support.wx.AuthApi;
import cn.j3code.feigncode.support.wx.request.Code2SessionRequest;
import cn.j3code.feigncode.support.wx.response.Code2SessionResponse;
import cn.j3code.feigncode.support.wx.response.GetTokenResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;
import java.util.Objects;

/**
 * @author J3
 * @package com.nchuatuo.scfeigncode.facade.impl
 * @createTime 2023/5/25 - 17:26
 * @description
 */
@Slf4j
@Component
@AllArgsConstructor
public class WxAuthApiImpl implements WxAuthApi {

    private static final String GETWXACODEUNLIMIT_URL = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token=%s";
    private static final String BASE_PREFIX = "data:image/png;base64,"; // base64图片固定前缀


    private final DefaultApiFactory defaultApiFactory;

    @Override
    public Code2SessionDTO code2Session(cn.j3code.feignapi.request.Code2SessionRequest request) {
        AuthApi authApi = defaultApiFactory.create(AuthApi.class, AuthApi.URL);

        Code2SessionRequest apiRequest = new Code2SessionRequest();
        apiRequest.setAppid(request.getAppid());
        apiRequest.setSecret(request.getSecret());
        apiRequest.setJsCode(request.getJsCode());
        apiRequest.setGrantType("authorization_code");
        Code2SessionResponse response = authApi.code2Session(apiRequest);
        log.info("={}", JSON.toJSONString(response));

        if (StringUtils.isNotBlank(response.getErrmsg())) {
            throw new SysException(response.getErrmsg());
        }

        return new Code2SessionDTO()
                .setOpenid(response.getOpenid())
                .setSessionKey(response.getSessionKey())
                .setUnionid(response.getUnionid());
    }

    @Override
    public GetTokenDTO getToken(GetTokenRequest request) {
        AuthApi authApi = defaultApiFactory.create(AuthApi.class, AuthApi.URL);

        GetTokenResponse token = authApi.getToken(request.getAppid(), request.getSecret());

        if (StringUtils.isNotBlank(token.getErrmsg())) {
            throw new SysException(token.getErrmsg());
        }

        return new GetTokenDTO()
                .setAccessToken(token.getAccess_token())
                .setExpiresIn(token.getExpires_in());
    }

    @Override
    public WxCodeDTO getWxCode(GetWxCodeRequest request) {
        String getminiqrQr = getminiqrQr(request.getScene(), request.getToken(), "pages/auth/index");

        if (Objects.isNull(getminiqrQr)) {
            throw new SysException("二维码生成出错！");
        }
        return new WxCodeDTO()
                .setWxCode(getminiqrQr);
    }

    /**
     * 生成小程序码返回base64字符串
     *
     * @param sceneStr    要携带的参数
     * @param accessToken 上面方法得到的token
     * @param page        要跳转的小程序页面（必须是已发布的）
     * @return
     */
    public static String getminiqrQr(String sceneStr, String accessToken, String page) {
        HttpURLConnection httpURLConnection = null;
        try {
            URL url = new URL(String.format(GETWXACODEUNLIMIT_URL, accessToken));
            httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");
            // 发送POST请求必须设置如下两行
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            // 获取URLConnection对象对应的输出流
            PrintWriter printWriter = new PrintWriter(httpURLConnection.getOutputStream());
            // 发送请求参数
            JSONObject paramJson = new JSONObject();
            paramJson.put("scene", sceneStr);
            paramJson.put("page", page);
            printWriter.write(paramJson.toString());
            // flush输出流的缓冲
            printWriter.flush();
            // 开始获取数据

            BufferedInputStream bis = new BufferedInputStream(httpURLConnection.getInputStream());
            try (InputStream is = httpURLConnection.getInputStream(); ByteArrayOutputStream baos = new ByteArrayOutputStream();) {
                byte[] buffer = new byte[1024];
                int len = -1;
                while ((len = is.read(buffer)) != -1) {
                    baos.write(buffer, 0, len);
                }
                return BASE_PREFIX + Base64.getEncoder().encodeToString(baos.toByteArray());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
        return null;
    }

}
