package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import mskswwmz.f_i_r_e.businness.value.*;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class BrigadeEmergencyAssignmentRecommender {

    ProblemSolver solver = new ProblemSolver();

    public RecommendationResult getUnitsRankingForReport(
            List<VehicleType> requiredTypes, List<ProcessedUnit> processedUnits, TimeSlot consideredTime, boolean takeFirst
    ) {
        val sortedUnits = processedUnits.stream()
                .sorted(Comparator.comparingLong(unit -> getTotalDuration(unit, consideredTime)))
                .toList();

        val isFirst = new AtomicBoolean(true);
        val missingTypes = new ArrayList<>(requiredTypes);
        val potentialUnits = new ArrayList<ProcessedUnit>();
        val finalRecommendations = new ArrayList<ProcessedUnit>();

        sortedUnits.stream().takeWhile(it -> !missingTypes.isEmpty())
                .forEach(unit -> {
                    val covered = coveredTypes(
                            unit.vehicleTypesWithVehicleId().values(),
                            missingTypes
                    );

                    if(isFirst.getAndSet(false) && takeFirst) {
                        if (covered.size() == 1) {
                            missingTypes.remove(covered.getFirst());
                            finalRecommendations.add(unit);
                            return;
                        }
                        else if (covered.size() > 1) {
                            potentialUnits.add(unit);
                            return;
                        }

                        finalRecommendations.add(unit);
                        return;
                    }

                    if (covered.isEmpty()) {
                        return;
                    }

                    if (covered.size() == 1 && potentialUnits.isEmpty()) {
                        missingTypes.remove(covered.getFirst());
                        finalRecommendations.add(unit);
                        return;
                    }

                    potentialUnits.add(unit);
                });

        if (!potentialUnits.isEmpty()) {

            List<ProblemSolver.AssignedUnit> bestAssignment = solver.findBestAssignment(
                    missingTypes,
                    potentialUnits,
                    consideredTime
            );

            for (ProblemSolver.AssignedUnit assignment : bestAssignment) {
                finalRecommendations.add(assignment.unit());
                missingTypes.remove(assignment.selectedType());
            }
        }

        isFirst.set(true);
        val finalRanking = ranking.stream().map(it -> {
            val isFirstInRanking = isFirst.getAndSet(false) && takeFirst;
            val totalArriveTime = getTotalDuration(it, consideredTime);
            val coveredVehicles = it.vehicleTypesWithVehicleId().values().stream().distinct().filter(requiredTypes::contains).toList();

            val explanation = UnitExplanation.builder()
                    .isFirst(isFirstInRanking)
                    .arrivalTime(totalArriveTime)
                    .coveredVehicles(coveredVehicles)
                    .build();

            return new RankingUnit(it, explanation);
        }).toList();

        return new RecommendationResult(finalRanking, missingTypes);
    }

    private long getTotalDuration(ProcessedUnit unit, TimeSlot timeSlot) {
        return unit.estimatedTravelDuration().getSeconds()
                + unit.unitStatistics().getOrCreateDispatchEstimation(timeSlot).getSeconds();
    }

    private List<VehicleType> coveredTypes(Collection<VehicleType> unitsVehicles, Collection<VehicleType> requiredTypes) {
        return unitsVehicles.stream().distinct().filter(requiredTypes::contains).toList();
    }
}
