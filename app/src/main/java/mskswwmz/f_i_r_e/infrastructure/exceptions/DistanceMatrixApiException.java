package mskswwmz.f_i_r_e.infrastructure.exceptions;

import mskswwmz.f_i_r_e.app.exceptions.DistanceServiceException;

public class DistanceMatrixApiException extends DistanceServiceException {
    public DistanceMatrixApiException(String message) {
        super(message);
    }
}
