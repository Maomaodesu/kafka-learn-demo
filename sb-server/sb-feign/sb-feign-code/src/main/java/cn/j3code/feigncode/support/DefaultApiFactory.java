package cn.j3code.feigncode.support;

import cn.j3code.common.config.ParameterConfig;
import feign.Feign;
import feign.Logger;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import feign.okhttp.OkHttpClient;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author J3
 * @package com.nchuatuo.scfeigncode.support
 * @createTime 2023/5/26 - 9:43
 * @description
 */
@Component
@AllArgsConstructor
public class DefaultApiFactory implements ApiFactory {
    private final ParameterConfig parameterConfig;

    private final Map<String, Logger.Level> logLevelMap = Map.ofEntries(
            Map.entry("NONE", Logger.Level.NONE),
            Map.entry("BASIC", Logger.Level.BASIC),
            Map.entry("HEADERS", Logger.Level.HEADERS),
            Map.entry("FULL", Logger.Level.FULL)
    );

    @Override
    public <T> T create(Class<T> service, String url) {

        return Feign.builder()
                .encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder())
                .client(new OkHttpClient())
                .logger(new DefaultLogger())
                .logLevel(getLogLevel())
                .target(service, url);
    }

    private Logger.Level getLogLevel() {
        //         NONE,
        //         BASIC,
        //         HEADERS,
        //         FULL;
        return logLevelMap.get(parameterConfig.getFeignLogLevel());
    }
}
