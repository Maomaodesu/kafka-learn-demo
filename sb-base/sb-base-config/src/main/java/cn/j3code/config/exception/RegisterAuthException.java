package cn.j3code.config.exception;


public class RegisterAuthException extends RuntimeException {
    public RegisterAuthException() {
    }
    public RegisterAuthException(String message, Object... args) {
        super(String.format(message, args));
    }

    public RegisterAuthException(String message, Throwable cause, Object... args) {
        super(String.format(message, args), cause);
    }

    public RegisterAuthException(Throwable cause) {
        super(cause);
    }

}
