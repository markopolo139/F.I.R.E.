package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.businness.entities.RecommendationResult;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class BrigadeEmergencyAssignmentRecommender {
    int rankingSize;

    public RecommendationResult getUnitsRankingForReport(List<VehicleType> requiredTypes, List<ProcessedUnit> processedUnits) {
        val ranking = processedUnits.stream()
                .filter(it -> it.vehicleTypesWithVehicleId().values().stream().anyMatch(requiredTypes::contains))
                .sorted(Comparator.comparing(ProcessedUnit::estimatedTravelDuration))
                .limit(rankingSize)
                .toList();

        val foundTypes = ranking.stream()
                .flatMap(it -> it.vehicleTypesWithVehicleId().values().stream())
                .collect(Collectors.toSet());

        return new RecommendationResult(ranking, requiredTypes.stream().filter(type -> !foundTypes.contains(type)).toList());
    }
}
