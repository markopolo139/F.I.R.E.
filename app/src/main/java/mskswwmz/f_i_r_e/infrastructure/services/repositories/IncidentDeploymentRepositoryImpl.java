package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Component;

import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppIncidentDeployment;
import mskswwmz.f_i_r_e.app.services.repositories.IncidentDeploymentRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.IncidentDeploymentJPARepository;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class IncidentDeploymentRepositoryImpl implements IncidentDeploymentRepository {
    IncidentDeploymentJPARepository incidentDeploymentJPARepository;

    @Override
    public List<AppIncidentDeployment> getByUnitId(Integer unitId) {
        val deployments = incidentDeploymentJPARepository.findByUnitId(unitId);
        return deployments.stream().map(EntityConverter::incidentDeploymentFromEntity).toList();
    }

    @Override
    public List<AppIncidentDeployment> getAllWithUnitStatisticsForCalculatingStatistics() {
        val deployments = incidentDeploymentJPARepository.findAllWithUnitStatistics();
        return deployments.stream().map(EntityConverter::incidentDeploymentFromEntityForStatistics).toList();
    }
}
