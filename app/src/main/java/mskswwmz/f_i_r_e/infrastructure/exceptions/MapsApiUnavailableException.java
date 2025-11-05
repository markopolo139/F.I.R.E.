package mskswwmz.f_i_r_e.infrastructure.exceptions;

public class MapsApiUnavailableException extends InfrastuctureException {

    public MapsApiUnavailableException() {
        super("The Maps API service is currently unavailable or returned a severe error.");
    }

    public MapsApiUnavailableException(String message) {
        super(message);
    }

    public MapsApiUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}