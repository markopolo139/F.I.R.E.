package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import mskswwmz.f_i_r_e.app.exceptions.InvalidDispatchTimeWindowHoursException;
import mskswwmz.f_i_r_e.app.persistence.entities.IncidentDeployment;
import mskswwmz.f_i_r_e.app.persistence.entities.Unit;
import mskswwmz.f_i_r_e.app.persistence.entities.Vehicle;
import mskswwmz.f_i_r_e.app.persistence.repositories.IncidentDeploymentRepository;
import mskswwmz.f_i_r_e.app.persistence.repositories.UnitRepository;
import mskswwmz.f_i_r_e.app.services.base.BaseService;
import mskswwmz.f_i_r_e.businness.value.VehicleType;
import mskswwmz.f_i_r_e.app.persistence.repositories.VehicleRepository;
import mskswwmz.f_i_r_e.businness.value.utils.TimeUtils;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UnitService extends BaseService<Unit, UnitRepository> {
    VehicleRepository vehicleRepository;
    IncidentDeploymentRepository incidentDeploymentRepository;

    public UnitService(
            UnitRepository unitRepository,
            VehicleRepository vehicleRepository,
            IncidentDeploymentRepository incidentDeploymentRepository
    ) {
        super(unitRepository);
        this.vehicleRepository = vehicleRepository;
        this.incidentDeploymentRepository = incidentDeploymentRepository;
    }

    public Map<Integer, VehicleType> getAvailableVehicles(Integer unitId) {
        return vehicleRepository.findByUnitId(unitId).stream()
                .collect(Collectors.toMap(Vehicle::getId, Vehicle::getType));
    }

    public Double calculateUnitDispatchEstimation(Integer unitId, int dispatchTimeWindowHours) {
        val minWindowHour = 0;
        val maxWindowHour = 12;

        if (dispatchTimeWindowHours < minWindowHour || dispatchTimeWindowHours > maxWindowHour)
            throw new InvalidDispatchTimeWindowHoursException(dispatchTimeWindowHours, minWindowHour, maxWindowHour);

        final LocalTime now = LocalTime.now();
        final LocalTime from = now.minusHours(dispatchTimeWindowHours);
        final LocalTime to = now.plusHours(dispatchTimeWindowHours);

        List<IncidentDeployment> deployments = incidentDeploymentRepository.findByUnitId(unitId);

        return deployments.stream()
                .filter(deployment -> TimeUtils.isBetween(deployment.getAlertTime().toLocalTime(), from, to))
                .flatMap(deployment -> deployment.getDeployedVehicles().stream()
                        .filter(deploymentVehicle -> deploymentVehicle.getDepartureTime() != null)
                        .map(deploymentVehicle -> Duration.between(deployment.getAlertTime(), deploymentVehicle.getDepartureTime()).toSeconds()))
                .mapToLong(Long::longValue)
                .average()
                .orElse(0);
    }

}
