package mskswwmz.f_i_r_e.businness.services;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.businness.entities.IncidentDeployment;
import mskswwmz.f_i_r_e.businness.entities.Unit;
import mskswwmz.f_i_r_e.businness.entities.UnitStatistics;
import mskswwmz.f_i_r_e.businness.entities.UnitStatisticsDispatchEstimation;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;

public class IncidentService {

    public Set<Unit> calculateAllUnitsDispatchEstimations(List<IncidentDeployment> incidentDeployments) {
        record UnitEstimatedDispatchTimes(Unit unit, TimeSlot timeSlot, long seconds) { }

        Map<Unit, Map<TimeSlot, Double>> unitsDispatchEstimationsMap = incidentDeployments.stream()
                .flatMap(deployment -> deployment.getDeployedVehicles().stream()
                        .filter(deploymentVehicle -> deploymentVehicle.getDepartureTime() != null)
                        .map(deploymentVehicle ->
                                new UnitEstimatedDispatchTimes(
                                        deployment.getUnit(),
                                        TimeSlot.fromTime(deployment.getAlertTime().toLocalTime()),
                                        Duration.between(deployment.getAlertTime(), deploymentVehicle.getDepartureTime()).getSeconds()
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

        return unitsDispatchEstimationsMap.keySet();
    }
}
