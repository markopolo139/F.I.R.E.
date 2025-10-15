package mskswwmz.f_i_r_e.infrastructure.exceptions;

public class InfrastuctureException extends Exception {
    public InfrastuctureException() {
    }

    public InfrastuctureException(String message) {
        super(message);
    }

    public InfrastuctureException(String message, Throwable cause) {
        super(message, cause);
    }

    public InfrastuctureException(Throwable cause) {
        super(cause);
    }

    public InfrastuctureException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
