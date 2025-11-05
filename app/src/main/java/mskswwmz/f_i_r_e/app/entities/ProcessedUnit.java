package mskswwmz.f_i_r_e.app.entities;

import java.util.Map;

import mskswwmz.f_i_r_e.businness.value.VehicleType;

public record ProcessedUnit(
        AppUnit unit, long estimatedTravelTime, AppUnitStatistics unitStatistics, Map<Integer, VehicleType> vehicleTypesWithVehicleId
) { }
