package mskswwmz.f_i_r_e.infrastructure.config;

import com.google.maps.GeoApiContext;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import mskswwmz.f_i_r_e.businness.services.*;

@Log4j2
@Configuration
public class AppConfig {
    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.build();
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
    public BrigadeEmergencyAssignmentRecommender brigadeEmergencyAssignmentRecommenderBean(@Value("${recommender.ranking.limit}") int rankingLimit) {
        return new BrigadeEmergencyAssignmentRecommender(rankingLimit);
    }

    @Bean
    public GeoApiContext geoApiContext(@Value("${google.maps.api.key}") String apiKey) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            log.fatal("API key is null or empty, set even empty value in application properties (path: google.maps.api.key)");
            throw new IllegalArgumentException("Google Maps API Key must be set in application properties or environment variables.");
        }

        return new GeoApiContext.Builder().apiKey(apiKey).build();
    }
}
