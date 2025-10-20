package cn.j3code.gateway.filter;

import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.util.IpUtil;
import cn.j3code.config.vo.FailInfo;
import cn.j3code.gateway.handler.AuthHandler;
import cn.j3code.gateway.handler.IpBlackListHandler;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * @author J3（about：https://j3code.cn）
 * @package cn.j3code.gateway.filter
 * @createTime 2022/11/30 - 21:51
 * @description
 */
@Slf4j
@Component
@Order(-100)
@Data
@ConfigurationProperties(prefix = "sb.global-filter")
public class TokenAuthGlobalFilter implements GlobalFilter {

    private final ObjectMapper objectMapper;
    private final AuthHandler authHandler;
    private final IpBlackListHandler ipBlackListHandler;

    public TokenAuthGlobalFilter(ObjectMapper objectMapper, AuthHandler authHandler, IpBlackListHandler ipBlackListHandler) {
        this.objectMapper = objectMapper;
        this.authHandler = authHandler;
        this.ipBlackListHandler = ipBlackListHandler;
    }

    /**
     * 忽略认证url
     */
    private Set<String> ignoreUrlSet = Set.of(
            "/login",
            "/register"
    );

    /**
     * 认证标识
     */
    private String authorization = "Authorization";


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // ip 黑名单处理
        if (Boolean.TRUE.equals(ipBlackListHandler.checkIp(exchange.getRequest()))) {
            // 写一个统一错误JSON出去
            return autoError(exchange.getResponse(), new FailInfo(SysExceptionEnum.IP_BLACK_LIST_ERROR));
        }

        // 获取请求url
        // http://127.0.0.1:7210/sb-user/v1/user/login
        String url = exchange.getRequest().getURI().getPath();

        // feign 请求检查
        if (url.contains(UrlPrefixConstants.FEIGN)) {
            // 写一个统一错误JSON出去，内部 feign 接口不允许外界访问，只能内部互调
            return autoError(exchange.getResponse(), new FailInfo(404, "请求接口不存在！"));
        }

        // 获取 token
        String token = exchange.getRequest().getHeaders().getFirst(authorization);

        // 重写请求头，为了向请求头中填充基本信息
        ServerHttpRequest.Builder mutate = exchange.getRequest().mutate();
        mutate.header("ip", IpUtil.getClientIpServerHttp(exchange.getRequest()));
        mutate.header("token", token);

        Map<String, Object> userMap = authHandler.getUserInfo(url, token);
        // 重写请求头，为了向请求头中填充用户基本信息
        mutate.header("phone", URLEncoder.encode(Objects.isNull(userMap.get("phone")) ? "" : userMap.get("phone").toString()), "UTF-8");
        mutate.header("nickname", URLEncoder.encode(Objects.isNull(userMap.get("nickname")) ? "" : userMap.get("nickname").toString()), "UTF-8");
        mutate.header("id", Objects.isNull(userMap.get("id")) ? "0" : userMap.get("id").toString());
        mutate.header("merchant", Objects.isNull(userMap.get("merchant")) ? "0" : userMap.get("merchant").toString());
        mutate.header("merchantId", Objects.isNull(userMap.get("merchantId")) ? "0" : userMap.get("merchantId").toString());

        // 忽略认证
        for (String ignoreUrl : ignoreUrlSet) {
            if (Boolean.TRUE.equals(ignore(url, ignoreUrl))) {
                // 放行
                return chain.filter(exchange.mutate().request(mutate.build()).build());
            }
        }

        // 认证逻辑
        ServerHttpResponse resp = exchange.getResponse();
        try {
            // 开始认证
            authHandler.auth(url, token);
            // 没出错，放行
            return chain.filter(exchange.mutate().request(mutate.build()).build());
        } catch (Exception e) {
            // 认证失败
            log.error("token认证失败：", e);
            // 写一个统一错误JSON出去
            return autoError(resp, new FailInfo(SysExceptionEnum.TOKEN_AUTH_ERROR));
        }
    }

    /**
     * 认证失败，返回统一结果集
     *
     * @param resp
     * @param failInfo
     * @return
     */
    private Mono<Void> autoError(ServerHttpResponse resp, FailInfo failInfo) {
        // 设置响应 code
        if (SysExceptionEnum.TOKEN_AUTH_ERROR.getCode().equals(failInfo.getCode())) {
            resp.setStatusCode(HttpStatus.UNAUTHORIZED);
        } else if (failInfo.getCode() == 404) {
            resp.setStatusCode(HttpStatus.NOT_FOUND);
        } else {
            resp.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        resp.getHeaders().add("Content-Type", "application/json;charset=UTF-8");

        String returnStr = "";
        try {
            returnStr = objectMapper.writeValueAsString(failInfo);
        } catch (JsonProcessingException e) {
            log.error(e.getMessage(), e);
        }
        DataBuffer buffer = resp.bufferFactory().wrap(returnStr.getBytes(StandardCharsets.UTF_8));

        return resp.writeWith(Flux.just(buffer));
    }


    /**
     * 忽略逻辑
     * 1、判断字符串存在（当前使用）
     * 2、用正则
     * 3、相似度算法（99%）
     *
     * @param url       ：请求url
     * @param ignoreUrl ： 忽略url
     * @return
     */
    private Boolean ignore(String url, String ignoreUrl) {
        if (Objects.isNull(url)) {
            throw new SysException("请求 url 有误！");
        }
        return url.contains(ignoreUrl);
    }

}
