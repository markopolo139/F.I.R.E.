package mskswwmz.f_i_r_e.infrastructure.services;

import com.app.businness.DistanceService;
import com.google.maps.GeoApiContext;
import com.google.maps.DistanceMatrixApi;
import com.google.maps.model.TravelMode;
import com.google.maps.model.DistanceMatrix;
import com.google.maps.model.DistanceMatrixElement;
import com.google.maps.model.DistanceMatrixRow;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
public class DistanceServiceImplementation implements DistanceServiceInterface {

    private final GeoApiContext context;

    public GoogleMapsDistanceService(@Value("${google.maps.api.key}") String apiKey) {

        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalArgumentException("Google Maps API Key must be set in application properties or environment variables.");
        }

        this.context = new GeoApiContext.Builder()
                .apiKey(apiKey)
                .build();
    }

    @Override
    public String getDistanceAndTime(String originAddress, String destinationAddress) throws Exception {

        DistanceMatrix result = DistanceMatrixApi.newRequest(context)
                .origins(originAddress)
                .destinations(destinationAddress)
                .mode(TravelMode.DRIVING) // Car route
                .await();

        if (result.rows.length == 0 || result.rows[0].elements.length == 0) {
            throw new Exception("No route found between the addresses.");
        }

        DistanceMatrixRow row = result.rows[0];
        DistanceMatrixElement element = row.elements[0];

        if (element.status != com.google.maps.model.Response.Status.OK) {
            throw new Exception("API returned status: " + element.status.toString());
        }

        String distance = element.distance.humanReadable;
        String duration = element.duration.humanReadable;

        return distance, duration;
    }

    public void close() {
        if (context != null) {
            context.shutdown();
        }
    }
}