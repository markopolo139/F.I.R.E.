package mskswwmz.f_i_r_e.businness.services;

import lombok.extern.log4j.Log4j2;
import lombok.val;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.IncidentDeployment;
import mskswwmz.f_i_r_e.businness.exceptions.InvalidDispatchTimeWindowHoursException;
import mskswwmz.f_i_r_e.businness.value.utils.TimeUtils;

@Log4j2
public class UnitService {
    public Double calculateUnitDispatchEstimation(List<IncidentDeployment> deployments, int dispatchTimeWindowHours) {
        val minWindowHour = 0;
        val maxWindowHour = 12;

        if (dispatchTimeWindowHours < minWindowHour || dispatchTimeWindowHours > maxWindowHour) {
            log.error("Invalid dispatch time window hours provided: {}", dispatchTimeWindowHours);
            throw new InvalidDispatchTimeWindowHoursException(dispatchTimeWindowHours, minWindowHour, maxWindowHour);
        }

        final LocalTime now = LocalTime.now();
        final LocalTime from = now.minusHours(dispatchTimeWindowHours);
        final LocalTime to = now.plusHours(dispatchTimeWindowHours);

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
