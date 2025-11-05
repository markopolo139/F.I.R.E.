package mskswwmz.f_i_r_e.infrastructure.exceptions;

public class GeocodingApiException extends InfrastuctureException {
    public GeocodingApiException(String location) {
        super("Error while trying to fetch geocoding for location (%s).".formatted(location));
    }
}
