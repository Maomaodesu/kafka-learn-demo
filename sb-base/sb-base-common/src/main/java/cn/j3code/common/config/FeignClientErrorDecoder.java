package cn.j3code.common.config;

import cn.j3code.config.exception.GlobalFeignException;
import cn.j3code.config.exception.SysCodeException;
import cn.j3code.config.exception.SysException;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

import static feign.FeignException.errorStatus;

/**
 * @author J3
 * @package cn.j3code.common.config
 * @createTime 2023/7/6 - 12:22
 * @description
 */
@Slf4j
@Configuration
public class FeignClientErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        // 目前先只处理 GlobalFeignException 异常
        if (response.status() == GlobalFeignException.code) {
            try {
                String message = response.headers().get("message").iterator().next();
                return new SysCodeException(response.status(), URLDecoder.decode(message, "utf-8"));
            } catch (UnsupportedEncodingException e) {
            }
            return new SysException("服务端出错！");
        }

        // 其余不处理，走默认方法
        return errorStatus(s, response);
    }
}
