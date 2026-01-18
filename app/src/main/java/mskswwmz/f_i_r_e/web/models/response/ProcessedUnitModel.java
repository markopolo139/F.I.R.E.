package mskswwmz.f_i_r_e.web.models.response;

import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.UnitStatistics;
import mskswwmz.f_i_r_e.businness.value.UnitExplanation;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

public record ProcessedUnitModel(
        UnitModel unit, VehicleType selectedVehicle, long estimatedTravelDurationInSeconds, UnitStatistics statistics,
        List<VehicleType> vehicleTypes, UnitExplanation explanation
) { }
