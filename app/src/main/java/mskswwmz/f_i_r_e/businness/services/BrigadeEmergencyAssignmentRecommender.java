package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.experimental.FieldDefaults;
import lombok.val;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

import mskswwmz.f_i_r_e.businness.value.*;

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

            List<AssignedUnit> bestAssignment = findBestAssignment(
                    missingTypes,
                    potentialUnits,
                    consideredTime
            );

            for (AssignedUnit assignment : bestAssignment) {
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

    // A simple wrapper to track WHICH vehicle type the unit was selected for
    private record AssignedUnit(ProcessedUnit unit, VehicleType selectedType) {}

    // Update the result wrapper to use the new record
    private record AssignmentResult(
            List<AssignedUnit> assignments,
            long totalDuration,
            int fulfilledCount
    ) {}

    private List<AssignedUnit> findBestAssignment(
            List<VehicleType> requirements,
            List<ProcessedUnit> candidates,
            TimeSlot timeSlot
    ) {
        return solveRecursively(requirements, candidates, 0, new HashSet<>(), timeSlot).assignments;
    }

        private AssignmentResult solveRecursively(
            List<VehicleType> requirements,
            List<ProcessedUnit> candidates,
            int reqIndex,
            Set<String> usedUnitIds,
            TimeSlot timeSlot
    ) {
        // Base Case
        if (reqIndex >= requirements.size()) {
            return new AssignmentResult(new ArrayList<>(), 0L, 0);
        }

        VehicleType currentType = requirements.get(reqIndex);

        // Option 1: Skip this requirement (try to fulfill others)
        AssignmentResult bestResult = solveRecursively(
                requirements, candidates, reqIndex + 1, usedUnitIds, timeSlot
        );

        // Option 2: Try to assign a unit
        for (ProcessedUnit unit : candidates) {

            // Check if unit is available AND has the SPECIFIC type we are looking for currently
            if (!usedUnitIds.contains(unit.unit().getName()) &&
                    unit.vehicleTypesWithVehicleId().values().contains(currentType)) {

                usedUnitIds.add(unit.unit().getName());

                AssignmentResult subResult = solveRecursively(
                        requirements, candidates, reqIndex + 1, usedUnitIds, timeSlot
                );

                usedUnitIds.remove(unit.unit().getName());

                long currentUnitCost = getTotalDuration(unit, timeSlot);
                long pathTotalCost = subResult.totalDuration + currentUnitCost;
                int pathFulfilled = subResult.fulfilledCount + 1;

                if (pathFulfilled > bestResult.fulfilledCount ||
                        (pathFulfilled == bestResult.fulfilledCount && pathTotalCost < bestResult.totalDuration)) {

                    // HERE IS THE CHANGE:
                    // We wrap the unit AND the type we just satisfied into the result list
                    val newAssignments = new ArrayList<AssignedUnit>();

                    newAssignments.add(new AssignedUnit(unit, currentType)); // Capture the specific type
                    newAssignments.addAll(subResult.assignments);

                    bestResult = new AssignmentResult(newAssignments, pathTotalCost, pathFulfilled);
                }
            }
        }

        return bestResult;
    }
}
