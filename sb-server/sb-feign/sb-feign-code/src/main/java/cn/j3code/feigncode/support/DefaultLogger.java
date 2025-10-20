package cn.j3code.feigncode.support;

import feign.Logger;
import lombok.extern.slf4j.Slf4j;

/**
 * @author J3
 * @package com.nchuatuo.scfeigncode.support
 * @createTime 2023/5/26 - 12:02
 * @description
 */
@Slf4j
public class DefaultLogger extends Logger {
    @Override
    protected void log(String configKey, String format, Object... args) {
        log.info("{} {}", configKey, String.format(format, args));
    }
}
