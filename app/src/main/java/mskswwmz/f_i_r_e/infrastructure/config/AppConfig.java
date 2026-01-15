package mskswwmz.f_i_r_e.infrastructure.config;

import com.google.maps.GeoApiContext;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.impl.DefaultHttpRequestRetryStrategy;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.core5.util.TimeValue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.TimeUnit;

import mskswwmz.f_i_r_e.businness.services.BrigadeEmergencyAssignmentRecommender;
import mskswwmz.f_i_r_e.businness.services.IncidentService;
import mskswwmz.f_i_r_e.businness.services.ReportClassificationToVehicleTypesMapper;
import mskswwmz.f_i_r_e.businness.services.UnitService;
import mskswwmz.f_i_r_e.businness.config.BusinessProperties;
import jakarta.annotation.PostConstruct;

@Slf4j
@Configuration
public class AppConfig {

    @Value("${units.statistics.departure.time}")
    private int defaultDepartureTime;

    @PostConstruct
    public void init() {
        BusinessProperties.setDefaultDepartureTimeSeconds(defaultDepartureTime);
    }

    @Bean
    public RestTemplate restTemplate() {
        DefaultHttpRequestRetryStrategy retryStrategy = new DefaultHttpRequestRetryStrategy(
                15,
                TimeValue.of(5, TimeUnit.SECONDS)
        );

        HttpClient httpClient = HttpClientBuilder.create()
                .setRetryStrategy(retryStrategy)
                .build();

        HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory(httpClient);
        return new RestTemplate(factory);
    }

    @Bean
    public UnitService unitServiceBean() {
        return new UnitService();
    }

    @Bean
    public IncidentService incidentServiceBean() {
        return new IncidentService();
    }

    @Bean
    public BrigadeEmergencyAssignmentRecommender brigadeEmergencyAssignmentRecommenderBean() {
        return new BrigadeEmergencyAssignmentRecommender();
    }

    @Bean
    public GeoApiContext geoApiContext(@Value("${google.maps.api.key}") String apiKey) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            log.error("API key is null or empty, set even empty value in application properties (path: google.maps.api.key)");
            throw new IllegalArgumentException("Google Maps API Key must be set in application properties or environment variables.");
        }

        return new GeoApiContext.Builder().apiKey(apiKey).build();
    }

    @Bean
    public ReportClassificationToVehicleTypesMapper reportClassificationToVehicleTypesMapper() {
        return new ReportClassificationToVehicleTypesMapper();
    }
}
