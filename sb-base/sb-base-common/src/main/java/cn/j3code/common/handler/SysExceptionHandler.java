package cn.j3code.common.handler;

import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.GlobalFeignException;
import cn.j3code.config.exception.SysCodeException;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.exception.TokenAuthException;
import cn.j3code.config.vo.FailInfo;
import com.mysql.cj.jdbc.exceptions.MysqlDataTruncation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import javax.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Objects;

/**
 * @author J3（about：https://j3code.cn）
 * @package cn.j3code.common.handler
 * @createTime 2022/11/26 - 16:01
 * @description
 */
@Slf4j
@RestControllerAdvice
public class SysExceptionHandler {

    /**
     * 最大的兜底错误处理
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(value = Exception.class)
    public FailInfo exception(Exception ex) {
        log.error("Exception_info:{}", ex.getMessage());
        log.error("Exception_info:", ex);
        var failInfo = FailInfo.builder().exception(ex.getMessage()).build();
        return failInfo;
    }

    /**
     * 全局的 feign 异常处理
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(value = GlobalFeignException.class)
    public void globalFeignException(HttpServletResponse response, Exception ex) {
        log.error("Exception_info:", ex);
        response.setStatus(GlobalFeignException.code);
        response.addHeader("code", GlobalFeignException.code.toString());
        try {
            response.addHeader("message", URLEncoder.encode(ex.getMessage(), "utf-8"));
        } catch (UnsupportedEncodingException e) {
        }
    }

    /**
     * 参数绑定错误
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(value = BindException.class)
    public FailInfo exception(BindException ex) {
        String defaultMessage = Objects.requireNonNull(ex.getBindingResult().getFieldError()).getDefaultMessage();
        log.error("Exception_info:{}", defaultMessage);
        log.error("Exception_info:", ex);
        var failInfo = FailInfo.builder().exception(defaultMessage).build();
        return failInfo;
    }

    /**
     * 文件过大异常
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(value = MaxUploadSizeExceededException.class)
    public FailInfo maxUploadSizeExceededException(MaxUploadSizeExceededException ex) {
        String substring = ex.getMessage().substring(ex.getMessage().lastIndexOf("(") + 1);
        substring = substring.substring(0, substring.lastIndexOf(")"));
        // mb
        int size = Integer.parseInt(substring) / 1024 / 1024;
        FailInfo failInfo = new FailInfo(500, String.format("请上传小于或等于 %sMB 大小文件！", size));
        return failInfo;
    }

    @ExceptionHandler(value = SysCodeException.class)
    public FailInfo ldCodeException(SysCodeException ex) {
        log.error("Exception_info:{}", ex.getMessage());
        log.error("Exception_info:", ex);
        FailInfo failInfo = new FailInfo(ex.getCode(), ex.getMessage());
        return failInfo;
    }

    @ExceptionHandler(value = SysException.class)
    public FailInfo sysException(Exception ex) {
        log.error("Exception_info:{}", ex.getMessage());
        log.error("Exception_info:", ex);
        var failInfo = FailInfo.builder().exception(ex.getMessage()).build();
        return failInfo;
    }

    @ExceptionHandler(value = TokenAuthException.class)
    public FailInfo tokenAuthException(Exception ex) {
        log.error("Exception_info:{}", ex.getMessage());
        log.error("Exception_info:", ex);
        return new FailInfo(SysExceptionEnum.TOKEN_AUTH_ERROR.getCode(), ex.getMessage());
    }


    @ExceptionHandler(value = MysqlDataTruncation.class)
    public FailInfo mysqlDataTruncation(Exception ex) {
        log.error("Exception_info:{}", ex.getMessage());
        log.error("Exception_info:", ex);
        return new FailInfo(500, ex.getMessage());
    }

    @ExceptionHandler(value = DataIntegrityViolationException.class)
    public FailInfo dataIntegrityViolationException(Exception ex) {
        log.error("Exception_info:{}", ex.getMessage());
        log.error("Exception_info:", ex);
        String message = ex.getMessage();
        String[] split = message.split("\r\n###");
        for (String str : split) {
            if (str.trim().isBlank() || str.trim().contains("Error")) {
                continue;
            }
            String[] split1 = str.split(":");
            if (split1.length > 0) {
                message = split1[split1.length - 1].trim();
            }
        }
        return new FailInfo(500, message);
    }
}
