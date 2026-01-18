package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Service;

import mskswwmz.f_i_r_e.app.entities.AppUnit;
import mskswwmz.f_i_r_e.app.services.repositories.IncidentDeploymentRepository;
import mskswwmz.f_i_r_e.app.services.repositories.UnitRepository;
import mskswwmz.f_i_r_e.businness.entities.IncidentDeployment;
import mskswwmz.f_i_r_e.businness.services.IncidentService;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class IncidentInteractor {
    UnitRepository unitRepository;
    IncidentDeploymentRepository incidentDeploymentRepository;
    IncidentService incidentService;

    public IncidentInteractor(UnitRepository unitRepository, IncidentDeploymentRepository incidentDeploymentRepository, IncidentService incidentService) {
        this.unitRepository = unitRepository;
        this.incidentDeploymentRepository = incidentDeploymentRepository;
        this.incidentService = incidentService;
    }

    public void calculateAllUnitsDispatchEstimations() {
        val incidentDeployments = incidentDeploymentRepository.getAllWithUnitStatisticsForCalculatingStatistics().stream()
                .map(IncidentDeployment.class::cast).toList();

        val businessResult = incidentService.calculateAllUnitsDispatchEstimations(incidentDeployments).stream()
                .map(AppUnit.class::cast).toList();

        businessResult.forEach(AppUnit::mapUnitStatisticsToApp);

        unitRepository.saveAll(businessResult);
    }
}
