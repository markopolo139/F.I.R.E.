package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import mskswwmz.f_i_r_e.businness.entities.RecommendationResult;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class BrigadeEmergencyAssignmentRecommender {

    public RecommendationResult getUnitsRankingForReport(
            List<VehicleType> requiredTypes, List<ProcessedUnit> processedUnits, TimeSlot consideredTime, boolean takeFirst
    ) {
        val sortedUnits = processedUnits.stream()
                .sorted(Comparator.comparingLong(unit -> getTotalDuration(unit, consideredTime)))
                .toList();

        val isFirst = new AtomicBoolean(true);
        val missingTypes = new ArrayList<>(requiredTypes);

        val ranking = sortedUnits.stream()
                .takeWhile(it -> !missingTypes.isEmpty())
                .filter(unit -> {
                    boolean first = isFirst.getAndSet(false);

                    boolean isUseful = false;
                    for (val vehicle : unit.vehicleTypesWithVehicleId().values()) {
                        if (missingTypes.remove(vehicle)) isUseful = true;
                    }
                    return isUseful || (first && takeFirst);
                })
                .toList();

        return new RecommendationResult(ranking, missingTypes);
    }

    private long getTotalDuration(ProcessedUnit unit, TimeSlot timeSlot) {
        return unit.estimatedTravelDuration().getSeconds()
                + unit.unitStatistics().getOrCreateDispatchEstimation(timeSlot).getSeconds();
    }
}
