package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

import mskswwmz.f_i_r_e.app.entities.AppUnit;
import mskswwmz.f_i_r_e.app.entities.ProcessedUnit;
import mskswwmz.f_i_r_e.app.services.repositories.UnitStatisticsRepository;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class ProcessedUnitService {
    IncidentInteractor incidentInteractor;
    UnitStatisticsRepository unitStatisticsRepository;
    UnitInteractor unitInteractor;

    public List<ProcessedUnit> getProcessedUnit(Map<AppUnit, Long> unitsWithEstimatedTravelTime) {
        // For now manually calling this function, if there will be more units probably move this to schedule
        incidentInteractor.calculateAllUnitsDispatchEstimations();
        return unitsWithEstimatedTravelTime.entrySet().stream().map(entry -> {
            val unit = entry.getKey();
            val travelTime = entry.getValue();

            val vehicleTypes = unitInteractor.getAvailableVehicles(unit.getId());
            val unitStatistics = unitStatisticsRepository.getUnitStatistics(unit.getId());
            return new ProcessedUnit(unit, travelTime, unitStatistics, vehicleTypes);
        }).toList();
    }

}
