package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import mskswwmz.f_i_r_e.app.entities.AppUnit;
import mskswwmz.f_i_r_e.app.services.repositories.UnitStatisticsRepository;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class ProcessedUnitService {
    IncidentInteractor incidentInteractor;
    UnitStatisticsRepository unitStatisticsRepository;
    UnitInteractor unitInteractor;

    public List<ProcessedUnit> getProcessedUnits(Map<AppUnit, Duration> unitsWithEstimatedTravelDurationMap) {
        // For now manually calling this function, if there will be more units probably move this to schedule
        incidentInteractor.calculateAllUnitsDispatchEstimations();
        return unitsWithEstimatedTravelDurationMap.entrySet().stream().map(entry -> {
            val unit = entry.getKey();
            val travelDuration = entry.getValue();

            val vehicleTypes = unitInteractor.getAvailableVehicles(unit.getId());
            val unitStatistics = unitStatisticsRepository.getUnitStatistics(unit.getId());
            return new ProcessedUnit(unit, travelDuration, unitStatistics, vehicleTypes);
        }).toList();
    }
}
