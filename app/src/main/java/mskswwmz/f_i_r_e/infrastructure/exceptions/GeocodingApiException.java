package mskswwmz.f_i_r_e.infrastructure.exceptions;

import mskswwmz.f_i_r_e.app.exceptions.DistanceServiceException;

public class GeocodingApiException extends DistanceServiceException {
    public GeocodingApiException(String location) {
        super("Error while trying to fetch geocoding for location (%s).".formatted(location));
    }
}
