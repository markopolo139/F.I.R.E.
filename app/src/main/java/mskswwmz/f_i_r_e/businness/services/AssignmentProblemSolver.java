package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
public class AssignmentProblemSolver {
    static long COST_INF = 1_000_000_000_000_000L;
    static long COST_PENALTY = 1_000_000_000L;     //  Penalty for unfulfilled requirement

    record AssignedUnit(ProcessedUnit unit, VehicleType selectedType) {}

    List<AssignedUnit> findBestAssignment(
            List<VehicleType> requirements,
            List<ProcessedUnit> candidates,
            TimeSlot timeSlot
    ) {
        int r = requirements.size();
        int c = candidates.size();

        if (r == 0 || c == 0) {
            return new ArrayList<>();
        }

        int n = Math.max(r, c);

        long[][] costMatrix = createAssignmentMatrix(requirements, candidates, timeSlot);

        int[] assignment = executeHungarian(costMatrix);

        List<AssignedUnit> results = new ArrayList<>();
        
        for (int j = 1; j <= n; j++) {
            int i = assignment[j];
            
            if (i != 0) {
                int reqIdx = i - 1;
                int candIdx = j - 1;

                if (reqIdx < r && candIdx < c) {
                    // Check if the assignment is actually valid (not INF)
                    if (costMatrix[i][j] < COST_INF) {
                         results.add(new AssignedUnit(candidates.get(candIdx), requirements.get(reqIdx)));
                    }
                }
            }
        }

        return results;
    }

    private long[][] createAssignmentMatrix(
            List<VehicleType> requirements,
            List<ProcessedUnit> candidates,
            TimeSlot timeSlot
    ) {
        int r = requirements.size();
        int c = candidates.size();

        int n = Math.max(r, c);

        long[][] costMatrix = new long[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                int reqIdx = i - 1;
                int candIdx = j - 1;

                if (reqIdx < r && candIdx < c) {
                    // Real Requirement vs Real Candidate
                    VehicleType requiredType = requirements.get(reqIdx);
                    ProcessedUnit unit = candidates.get(candIdx);

                    if (unit.vehicleTypesWithVehicleId().values().stream().anyMatch(v -> v.name().startsWith(requiredType.name()))) {
                        long duration = unit.estimatedTravelDuration().getSeconds()
                                + unit.unitStatistics().getOrDefaultDispatchEstimation(timeSlot).getSeconds();
                        costMatrix[i][j] = duration;
                    } else {
                        costMatrix[i][j] = COST_INF;
                    }
                } else if (reqIdx < r && candIdx >= c) {
                    // Real Requirement vs Dummy Candidate (Unfulfilled Requirement)
                    costMatrix[i][j] = COST_PENALTY;
                } else if (reqIdx >= r && candIdx < c) {
                    // Dummy Requirement vs Real Candidate (Unused Unit)
                    costMatrix[i][j] = 0;
                } else {
                    // Dummy vs Dummy
                    costMatrix[i][j] = 0;
                }
            }
        }

        return costMatrix;
    }

    /**
     * Solves the Assignment Problem using the Hungarian Algorithm (Kuhn-Munkres).
     * Complexity: O(n^3)
     *
     * @param costMatrix 1-based square cost matrix [n+1][n+1]. Row 0 and Col 0 are ignored/used for helpers.
     * @return Array rowAssignment where rowAssignment[columnIdx] = rowIdx means Column columnIdx is assigned to Row rowIdx.
     */
    private int[] executeHungarian(long[][] costMatrix) {
        int matrixSize = costMatrix.length;
        long[] rowPotentials = new long[matrixSize];
        long[] colPotentials = new long[matrixSize];
        int[] rowAssignment = new int[matrixSize]; // rowAssignment[col] = row
        int[] pathParent = new int[matrixSize]; // stores the parent column in the alternating path

        for (int row = 1; row < matrixSize; row++) {
            rowAssignment[0] = row;
            int currentColumn = 0;
            long[] minCostToColumn = new long[matrixSize];
            Arrays.fill(minCostToColumn, Long.MAX_VALUE);
            boolean[] columnVisited = new boolean[matrixSize];

            while (rowAssignment[currentColumn] != 0) {  // While the current column is not assigned to dummy row 0
                columnVisited[currentColumn] = true;
                int startRow = rowAssignment[currentColumn];
                long potentialAdjustment = Long.MAX_VALUE;
                int nextColumn = 0;

                for (int col = 1; col < matrixSize; col++) {
                    if (!columnVisited[col]) {
                        long reducedCost = costMatrix[startRow][col] - rowPotentials[startRow] - colPotentials[col];
                        if (reducedCost < minCostToColumn[col]) {
                            minCostToColumn[col] = reducedCost;
                            pathParent[col] = currentColumn;
                        }
                        if (minCostToColumn[col] < potentialAdjustment) {
                            potentialAdjustment = minCostToColumn[col];
                            nextColumn = col;
                        }
                    }
                }
                for (int col = 0; col < matrixSize; col++) {
                    if (columnVisited[col]) {
                        rowPotentials[rowAssignment[col]] += potentialAdjustment;
                        colPotentials[col] -= potentialAdjustment;
                    } else {
                        minCostToColumn[col] -= potentialAdjustment;
                    }
                }
                currentColumn = nextColumn;
            }

            while (currentColumn != 0) {
                int previousColumn = pathParent[currentColumn];
                rowAssignment[currentColumn] = rowAssignment[previousColumn];
                currentColumn = previousColumn;
            }
        }

        return rowAssignment;
    }
}
