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
                    val coveredReqs = coveredRequirements(
                            unit.vehicleTypesWithVehicleId().values(),
                            missingTypes
                    );

                    if(isFirst.getAndSet(false) && takeFirst) {
                        if (coveredReqs.size() == 1) {
                            val req = coveredReqs.getFirst();
                            val actual = getMatchingActualType(unit, req);
                            missingTypes.remove(req);
                            finalRecommendations.add(
                                    new RankingUnit(
                                            unit, actual,
                                            UnitExplanation.builder().isFirst(true)
                                                    .arrivalTime(getTotalDuration(unit, consideredTime)).coveredVehicles(List.of(actual)).build()
                                    )
                            );
                            return;
                        }
                        else if (coveredReqs.size() > 1) {
                            potentialUnits.add(unit);
                            return;
                        }

                        finalRecommendations.add(new RankingUnit(
                                unit, unit.vehicleTypesWithVehicleId().values().iterator().next(),
                                UnitExplanation.builder().isFirst(true).arrivalTime(getTotalDuration(unit, consideredTime)).build()
                        ));
                        return;
                    }

                    if (coveredReqs.isEmpty()) {
                        return;
                    }

                    if (coveredReqs.size() == 1 && potentialUnits.isEmpty()) {
                        val req = coveredReqs.getFirst();
                        val actual = getMatchingActualType(unit, req);
                        missingTypes.remove(req);
                        finalRecommendations.add(new RankingUnit(
                                unit, actual,
                                UnitExplanation.builder().arrivalTime(getTotalDuration(unit, consideredTime)).coveredVehicles(List.of(actual)).build()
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
                val req = assignment.selectedType();
                val actual = getMatchingActualType(assignment.unit(), req);
                val coveredVehicles = getMatchingActualTypes(
                        assignment.unit().vehicleTypesWithVehicleId().values(),
                        requiredTypes
                );

                val unitExplanationBuilder = UnitExplanation.builder()
                        .arrivalTime(getTotalDuration(assignment.unit(), consideredTime)).coveredVehicles(coveredVehicles);

                if (takeFirst && Objects.equals(fastestUnit, assignment.unit())) {
                    unitExplanationBuilder.isFirst(true);
                }

                finalRecommendations.add(new RankingUnit(
                        assignment.unit(), actual,
                        unitExplanationBuilder.build()
                ));
                missingTypes.remove(req);
            }
        }

        return new RecommendationResult(finalRecommendations, missingTypes);
    }

    private long getTotalDuration(ProcessedUnit unit, TimeSlot timeSlot) {
        return unit.estimatedTravelDuration().getSeconds()
                + unit.unitStatistics().getOrCreateDispatchEstimation(timeSlot).getSeconds();
    }

    private List<VehicleType> coveredRequirements(Collection<VehicleType> unitsVehicles, Collection<VehicleType> requiredTypes) {
        return requiredTypes.stream()
                .filter(req -> unitsVehicles.stream().anyMatch(actual -> actual.name().startsWith(req.name())))
                .toList();
    }

    private VehicleType getMatchingActualType(ProcessedUnit unit, VehicleType requirement) {
        val vehicles = unit.vehicleTypesWithVehicleId().values();

        if (vehicles.contains(requirement)) {
            return requirement;
        }

        return vehicles.stream()
                .filter(actual -> actual.name().startsWith(requirement.name()))
                .findFirst()
                .orElse(requirement);
    }

    private List<VehicleType> getMatchingActualTypes(Collection<VehicleType> unitsVehicles, Collection<VehicleType> requiredTypes) {
        return unitsVehicles.stream()
                .filter(actual -> requiredTypes.stream().anyMatch(req -> actual.name().startsWith(req.name())))
                .distinct()
                .toList();
    }
}
