package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.app.persistence.entities.*;
import mskswwmz.f_i_r_e.app.persistence.repositories.IncidentDeploymentRepository;
import mskswwmz.f_i_r_e.app.persistence.repositories.IncidentRepository;
import mskswwmz.f_i_r_e.app.persistence.repositories.UnitRepository;
import mskswwmz.f_i_r_e.app.services.base.BaseService;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class IncidentService extends BaseService<Incident, IncidentRepository> {
    UnitRepository unitRepository;
    IncidentDeploymentRepository incidentDeploymentRepository;

    public IncidentService(IncidentRepository incidentRepository, UnitRepository unitRepository, IncidentDeploymentRepository incidentDeploymentRepository) {
        super(incidentRepository);
        this.unitRepository = unitRepository;
        this.incidentDeploymentRepository = incidentDeploymentRepository;
    }

    @Override
    protected void onAfterCreate(Incident incident) {
        super.onAfterCreate(incident);

        this.calculateEstimatedUnitsDispatchTime(incident.getId());
    }

    private void calculateEstimatedUnitsDispatchTime(Integer incidentId) {
        record UnitEstimatedDispatchTimes(Unit unit, TimeSlot timeSlot, long seconds) {}

        List<IncidentDeployment> incidentDeployments = incidentDeploymentRepository.findAllByIncidentIdWithUnitStatistics(incidentId);

        Map<Unit, Map<TimeSlot, Double>> unitsDispatchEstimationsMap = incidentDeployments.stream()
                .flatMap(id -> id.getDeployedVehicles().stream()
                        .filter(idv -> idv.getDepartureTime() != null)
                        .map(idv ->
                                new UnitEstimatedDispatchTimes(
                                        id.getUnit(),
                                        TimeSlot.fromTime(id.getAlertTime().toLocalTime()),
                                        Duration.between(id.getAlertTime(), idv.getDepartureTime()).getSeconds()
                                )
                        )
                )
                .collect(Collectors.groupingBy(
                        UnitEstimatedDispatchTimes::unit,
                        Collectors.groupingBy(
                                UnitEstimatedDispatchTimes::timeSlot,
                                Collectors.averagingLong(UnitEstimatedDispatchTimes::seconds)
                        )
                ));

        unitsDispatchEstimationsMap.forEach((unit, timeSlotMap) -> {
            UnitStatistics stats = unit.getOrCreateStatistics();

            timeSlotMap.forEach((timeSlot, estimatedSeconds) -> {
                UnitStatisticsDispatchEstimation dispatchEstimation = stats.getOrCreateDispatchEstimation(timeSlot);
                dispatchEstimation.setSeconds((int) Math.round(estimatedSeconds));
            });
        });

        unitRepository.saveAll(unitsDispatchEstimationsMap.keySet());
    }
}
