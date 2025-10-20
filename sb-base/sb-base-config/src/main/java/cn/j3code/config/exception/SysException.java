package cn.j3code.config.exception;


import cn.j3code.config.enums.SysExceptionEnum;

public class SysException extends RuntimeException {
    public SysException() {
    }

    public SysException(String message, Object... args) {
        super(String.format(message, args));
    }

    public SysException(SysExceptionEnum sysExceptionEnum, Object... args) {
        super(String.format(sysExceptionEnum.getDescription(), args));
    }

    public SysException(String message, Throwable cause, Object... args) {
        super(String.format(message, args), cause);
    }

    public SysException(Throwable cause) {
        super(cause);
    }

}
