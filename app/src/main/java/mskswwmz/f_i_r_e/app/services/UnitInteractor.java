package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.app.entities.AppIncidentDeployment;
import mskswwmz.f_i_r_e.app.entities.AppVehicle;
import mskswwmz.f_i_r_e.app.services.repositories.IncidentDeploymentRepository;
import mskswwmz.f_i_r_e.app.services.repositories.VehicleRepository;
import mskswwmz.f_i_r_e.businness.entities.IncidentDeployment;
import mskswwmz.f_i_r_e.businness.services.UnitService;
import mskswwmz.f_i_r_e.businness.value.VehicleType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UnitInteractor {
    VehicleRepository vehicleRepository;
    IncidentDeploymentRepository incidentDeploymentRepository;
    UnitService unitService;

    public UnitInteractor(
            VehicleRepository vehicleRepository,
            IncidentDeploymentRepository incidentDeploymentRepository,
            UnitService unitService
    ) {

        this.vehicleRepository = vehicleRepository;
        this.incidentDeploymentRepository = incidentDeploymentRepository;
        this.unitService = unitService;
    }

    public Map<Integer, VehicleType> getAvailableVehicles(Integer unitId) {
        return vehicleRepository.findByUnitId(unitId).stream()
                .collect(Collectors.toMap(AppVehicle::getId, AppVehicle::getType));
    }

    public Double calculateUnitDispatchEstimation(Integer unitId, int dispatchTimeWindowHours) {
        List<AppIncidentDeployment> deployments = incidentDeploymentRepository.findByUnitId(unitId);

        return unitService.calculateUnitDispatchEstimation(
                deployments.stream().map(IncidentDeployment.class::cast).collect(Collectors.toList()), dispatchTimeWindowHours
        );
    }

}
