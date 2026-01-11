package mskswwmz.f_i_r_e.businness.value;

import java.util.List;

public record RecommendationResult(List<RankingUnit> ranking, List<VehicleType> notCoveredVehicleTypes) { }
