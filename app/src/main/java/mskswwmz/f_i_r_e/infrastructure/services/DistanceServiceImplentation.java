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
    import lombok.SneakyThrows;
    
    import java.util.List;
    import java.time.Duration;
    
    // import mskswwmz.f_i_r_e.app.entities.ClassificationResult;
    import mskswwmz.f_i_r_e.app.services.DistanceServiceInterface;
    import mskswwmz.f_i_r_e.app.entities.TravelInfo;
    import mskswwmz.f_i_r_e.infrastructure.exceptions.MapsApiUnavailableException;
    
    @Service
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    public class DistanceServiceImplementation implements DistanceServiceInterface {
    
        GeoApiContext context;
    
        public GoogleMapsDistanceService(@Value("${google.maps.api.key}") String apiKey) {
    
            if (apiKey == null || apiKey.trim().isEmpty()) {
                throw new IllegalArgumentException("Google Maps API Key must be set in application properties or environment variables.");
            }
    
            this.context = new GeoApiContext.Builder()
                    .apiKey(apiKey)
                    .build();
        }
    
        @Override
        @SneakyThrows
        public TravelInfo getDistanceAndTime(String originAddress, String destinationAddress) {
    
            try {
                DistanceMatrix result = DistanceMatrixApi.newRequest(context)
                        .origins(originAddress)
                        .destinations(destinationAddress)
                        .mode(TravelMode.DRIVING)
                        .await();
    
                if (result.rows.length == 0 || result.rows[0].elements.length == 0) {
                    throw new MapsApiUnavailableException("No route found between the addresses.");
                }
    
                DistanceMatrixRow row = result.rows[0];
                DistanceMatrixElement element = row.elements[0];
    
                if (element.status != Status.OK) {
                    throw new MapsApiUnavailableException("API returned status: " + element.status.toString());
                }

                Distance apiDistance = element.distance;
                long durationInSeconds = element.duration.inSeconds;
                Duration javaDuration = Duration.ofSeconds(durationInSeconds);
                String humanDurationString = element.duration.humanReadable;
    
                return new TravelInfo(apiDistance, javaDuration, humanDurationString);
    
            } catch (ApiException | java.io.IOException | InterruptedException e) {
                throw new MapsApiUnavailableException("Failed to connect to Google Maps API.", e);
            }
        }
    
        public void close() {
            if (context != null) {
                context.shutdown();
            }
        }
    }