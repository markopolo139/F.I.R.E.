package mskswwmz.f_i_r_e.infrastructure.config;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import mskswwmz.f_i_r_e.businness.services.IncidentService;
import mskswwmz.f_i_r_e.businness.services.UnitService;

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
}
