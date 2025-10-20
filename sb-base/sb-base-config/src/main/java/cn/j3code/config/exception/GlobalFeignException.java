package cn.j3code.config.exception;

/**
 * @author J3
 * @package cn.j3code.config.exception
 * @createTime 2023/7/6 - 14:09
 * @description 全局 feign 异常，Feign 调用需要传递异常的，请抛这个异常出去
 */
public class GlobalFeignException extends RuntimeException {

    /**
     * 异常码
     */
    public final static Integer code = 577;

    public GlobalFeignException() {
    }
    public GlobalFeignException(String message, Object... args) {
        super(String.format(message, args));
    }

    public GlobalFeignException(String message, Throwable cause, Object... args) {
        super(String.format(message, args), cause);
    }

    public GlobalFeignException(Throwable cause) {
        super(cause);
    }
}
