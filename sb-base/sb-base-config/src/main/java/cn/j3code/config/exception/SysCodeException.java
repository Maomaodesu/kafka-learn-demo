package cn.j3code.config.exception;


import cn.j3code.config.vo.FailInfo;

public class SysCodeException extends RuntimeException {

    private Integer code;

    public Integer getCode() {
        return code;
    }

    public SysCodeException() {
    }

    public SysCodeException(Integer code, String message, Object... args) {
        super(String.format(message, args));
        this.code = code;
    }

    public SysCodeException(String message, Object... args) {
        super(String.format(message, args));
        this.code = FailInfo.DEFAULT_CODE;
    }

    public SysCodeException(String message, Throwable cause, Object... args) {
        super(String.format(message, args), cause);
        this.code = FailInfo.DEFAULT_CODE;
    }

    public SysCodeException(Throwable cause) {
        super(cause);
        this.code = FailInfo.DEFAULT_CODE;
    }

}
