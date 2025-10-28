package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

import mskswwmz.f_i_r_e.app.services.repositories.IncidentDeploymentVehicleRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.IncidentDeploymentJPARepository;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class IncidentDeploymentVehicleRepositoryImpl implements IncidentDeploymentVehicleRepository {
    IncidentDeploymentJPARepository incidentDeploymentJPARepository;
}
