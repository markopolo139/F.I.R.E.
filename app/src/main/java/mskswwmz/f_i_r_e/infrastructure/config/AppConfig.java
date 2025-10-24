package mskswwmz.f_i_r_e.infrastructure.config;

import mskswwmz.f_i_r_e.businness.services.IncidentService;
import mskswwmz.f_i_r_e.businness.services.UnitService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public UnitService unitServiceBean() {
        return new UnitService();
    }

    @Bean
    public IncidentService incidentServiceBean() {
        return new IncidentService();
    }
}
