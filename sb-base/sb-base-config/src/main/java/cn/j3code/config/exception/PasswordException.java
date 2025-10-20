package cn.j3code.config.exception;

/**
 * @author J3
 * @package cn.j3code.config.exception
 * @createTime 2023/6/26 - 17:59
 * @description
 */
public class PasswordException extends RuntimeException {
    public PasswordException() {
    }
    public PasswordException(String message, Object... args) {
        super(String.format(message, args));
    }

    public PasswordException(String message, Throwable cause, Object... args) {
        super(String.format(message, args), cause);
    }

    public PasswordException(Throwable cause) {
        super(cause);
    }

}