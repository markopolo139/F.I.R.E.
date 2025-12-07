package mskswwmz.f_i_r_e.businness.entities;

import java.util.List;

import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

public record RecommendationResult(List<ProcessedUnit> ranking, List<VehicleType> notCoveredVehicles) { }
