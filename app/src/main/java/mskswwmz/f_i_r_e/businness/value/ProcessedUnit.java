package mskswwmz.f_i_r_e.businness.value;

import mskswwmz.f_i_r_e.businness.entities.Unit;
import mskswwmz.f_i_r_e.businness.entities.UnitStatistics;

import java.time.Duration;
import java.util.Map;

public record ProcessedUnit(
        Unit unit,
        Duration estimatedTravelDuration,
        UnitStatistics unitStatistics,
        Map<Integer, VehicleType> vehicleTypesWithVehicleId
) {
}
