package mskswwmz.f_i_r_e.infrastructure.exceptions;

import mskswwmz.f_i_r_e.app.exceptions.DistanceServiceException;

public class MapsApiUnavailableException extends DistanceServiceException {
    public MapsApiUnavailableException(String message) {
        super(message);
    }

    public MapsApiUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}