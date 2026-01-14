package mskswwmz.f_i_r_e.infrastructure.services;

import com.google.maps.DistanceMatrixApi;
import com.google.maps.GeoApiContext;
import com.google.maps.GeocodingApi;
import com.google.maps.errors.ApiException;
import com.google.maps.model.*;
import lombok.AccessLevel;
import lombok.SneakyThrows;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;

import mskswwmz.f_i_r_e.app.entities.TravelInfo;
import mskswwmz.f_i_r_e.app.exceptions.DistanceServiceException;
import mskswwmz.f_i_r_e.app.services.DistanceService;
import mskswwmz.f_i_r_e.infrastructure.exceptions.DistanceMatrixApiException;
import mskswwmz.f_i_r_e.infrastructure.exceptions.GeocodingApiException;
import mskswwmz.f_i_r_e.infrastructure.exceptions.MapsApiUnavailableException;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DistanceServiceImpl implements DistanceService {

    GeoApiContext context;

    @Autowired
    public DistanceServiceImpl(GeoApiContext context) {
        this.context = context;
    }

    @Override
    public TravelInfo getDistanceAndTime(LatLng originGeoLocation, LatLng destinationGeoLocation) throws DistanceServiceException {

        try {
            DistanceMatrix result = DistanceMatrixApi.newRequest(context)
                    .origins(originGeoLocation)
                    .destinations(destinationGeoLocation)
                    .mode(TravelMode.DRIVING)
                    .await();

            if (result.rows.length == 0 || result.rows[0].elements.length == 0) {
                log.error("No route found between {} and {}", originGeoLocation, destinationGeoLocation);
                throw new DistanceMatrixApiException("No route found between " + originGeoLocation + " and " + destinationGeoLocation);
            }

            DistanceMatrixRow row = result.rows[0];
            DistanceMatrixElement element = row.elements[0];

            if (element.status != DistanceMatrixElementStatus.OK) {
                log.error("API returned an error status code {}", element.status);
                throw new DistanceMatrixApiException("API returned status: " + element.status.toString());
            }

            Distance apiDistance = element.distance;
            long durationInSeconds = element.duration.inSeconds;
            Duration javaDuration = Duration.ofSeconds(durationInSeconds);
            String humanDurationString = element.duration.humanReadable;

            return new TravelInfo(apiDistance.inMeters, javaDuration, humanDurationString);

        } catch (ApiException | java.io.IOException | InterruptedException e) {
            log.error("Failed to connect to Google Maps API", e);
            throw new MapsApiUnavailableException("Failed to connect to Google Maps API.", e);
        }
    }

    @Override
    @SneakyThrows
    public LatLng getLocationCoordinates(String location) {
        try {
            GeocodingResult[] response =  GeocodingApi.geocode(context, location).await();

            if (response.length == 0) {
                log.error("No location found for the provided location or error with google maps occurred.");
                throw new GeocodingApiException(location);
            }

            return response[0].geometry.location;

        } catch (ApiException | java.io.IOException | InterruptedException e) {
            log.error("Failed to connect to Google Maps API", e);
            throw new MapsApiUnavailableException("Failed to connect to Google Maps API.", e);
        }
    }
}