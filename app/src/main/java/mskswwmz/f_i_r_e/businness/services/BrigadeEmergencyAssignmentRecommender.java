package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

import mskswwmz.f_i_r_e.businness.value.*;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class BrigadeEmergencyAssignmentRecommender {

    AssignmentProblemSolver solver = new AssignmentProblemSolver();

    public RecommendationResult getUnitsRankingForReport(
            List<VehicleType> requiredTypes, List<ProcessedUnit> processedUnits, TimeSlot consideredTime, boolean takeFirst
    ) {
        val sortedUnits = processedUnits.stream()
                .sorted(Comparator.comparingLong(unit -> getTotalDuration(unit, consideredTime)))
                .toList();

        val fastestUnit = sortedUnits.isEmpty() ? null : sortedUnits.getFirst();
        val isFirst = new AtomicBoolean(true);
        val missingTypes = new ArrayList<>(requiredTypes);
        val potentialUnits = new ArrayList<ProcessedUnit>();
        val finalRecommendations = new ArrayList<RankingUnit>();

        sortedUnits.stream().takeWhile(it -> !missingTypes.isEmpty())
                .forEach(unit -> {
                    val covered = coveredTypes(
                            unit.vehicleTypesWithVehicleId().values(),
                            missingTypes
                    );

                    if(isFirst.getAndSet(false) && takeFirst) {
                        if (covered.size() == 1) {
                            missingTypes.remove(covered.getFirst());
                            finalRecommendations.add(
                                    new RankingUnit(
                                            unit, covered.getFirst(),
                                            UnitExplanation.builder().isFirst(true)
                                                    .arrivalTime(getTotalDuration(unit, consideredTime)).coveredVehicles(covered).build()
                                    )
                            );
                            return;
                        }
                        else if (covered.size() > 1) {
                            potentialUnits.add(unit);
                            return;
                        }

                        finalRecommendations.add(new RankingUnit(
                                unit, unit.vehicleTypesWithVehicleId().values().iterator().next(),
                                UnitExplanation.builder().isFirst(true).arrivalTime(getTotalDuration(unit, consideredTime)).build()
                        ));
                        return;
                    }

                    if (covered.isEmpty()) {
                        return;
                    }

                    if (covered.size() == 1 && potentialUnits.isEmpty()) {
                        missingTypes.remove(covered.getFirst());
                        finalRecommendations.add(new RankingUnit(
                                unit, covered.getFirst(),
                                UnitExplanation.builder().arrivalTime(getTotalDuration(unit, consideredTime)).coveredVehicles(covered).build()
                        ));
                        return;
                    }

                    potentialUnits.add(unit);
                });

        if (!potentialUnits.isEmpty()) {

            List<AssignmentProblemSolver.AssignedUnit> bestAssignment = solver.findBestAssignment(
                    missingTypes,
                    potentialUnits,
                    consideredTime
            );

            for (AssignmentProblemSolver.AssignedUnit assignment : bestAssignment) {
                val coveredVehicles = assignment.unit().vehicleTypesWithVehicleId().values().stream().distinct().filter(requiredTypes::contains).toList();

                val unitExplanationBuilder = UnitExplanation.builder()
                        .arrivalTime(getTotalDuration(assignment.unit(), consideredTime)).coveredVehicles(coveredVehicles);

                if (takeFirst && Objects.equals(fastestUnit, assignment.unit())) {
                    unitExplanationBuilder.isFirst(true);
                }

                finalRecommendations.add(new RankingUnit(
                        assignment.unit(), assignment.selectedType(),
                        unitExplanationBuilder.build()
                ));
                missingTypes.remove(assignment.selectedType());
            }
        }

        return new RecommendationResult(finalRecommendations, missingTypes);
    }

    private long getTotalDuration(ProcessedUnit unit, TimeSlot timeSlot) {
        return unit.estimatedTravelDuration().getSeconds()
                + unit.unitStatistics().getOrCreateDispatchEstimation(timeSlot).getSeconds();
    }

    private List<VehicleType> coveredTypes(Collection<VehicleType> unitsVehicles, Collection<VehicleType> requiredTypes) {
        return unitsVehicles.stream().distinct().filter(requiredTypes::contains).toList();
    }
}
