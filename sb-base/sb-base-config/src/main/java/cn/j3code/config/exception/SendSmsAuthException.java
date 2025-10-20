package cn.j3code.config.exception;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.config.exception
 * @createTime 2023/6/26 - 21:47
 * @description
 */
public class SendSmsAuthException  extends RuntimeException {
    public SendSmsAuthException() {
    }
    public SendSmsAuthException(String message, Object... args) {
        super(String.format(message, args));
    }

    public SendSmsAuthException(String message, Throwable cause, Object... args) {
        super(String.format(message, args), cause);
    }

    public SendSmsAuthException(Throwable cause) {
        super(cause);
    }

}
