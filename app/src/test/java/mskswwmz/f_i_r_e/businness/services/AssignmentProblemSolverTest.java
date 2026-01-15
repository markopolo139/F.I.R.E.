package mskswwmz.f_i_r_e.businness.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import mskswwmz.f_i_r_e.businness.entities.Unit;
import mskswwmz.f_i_r_e.businness.entities.UnitStatistics;
import mskswwmz.f_i_r_e.businness.entities.UnitStatisticsDispatchEstimation;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AssignmentProblemSolverTest {

    private final AssignmentProblemSolver solver = new AssignmentProblemSolver();

    @Mock
    private Unit unit1;
    @Mock
    private Unit unit2;

    @Test
    void shouldReturnEmptyListWhenRequirementsAreEmpty() {
        List<VehicleType> requirements = Collections.emptyList();
        List<ProcessedUnit> candidates = List.of(createProcessedUnit(unit1, VehicleType.GBA, 100));
        TimeSlot timeSlot = TimeSlot.DAY;

        List<AssignmentProblemSolver.AssignedUnit> result = solver.findBestAssignment(requirements, candidates, timeSlot);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyListWhenNoCandidatesMatch() {
        List<VehicleType> requirements = List.of(VehicleType.GBA);
        List<ProcessedUnit> candidates = List.of(createProcessedUnit(unit1, VehicleType.GCBA, 100));
        TimeSlot timeSlot = TimeSlot.DAY;

        List<AssignmentProblemSolver.AssignedUnit> result = solver.findBestAssignment(requirements, candidates, timeSlot);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldAssignSingleMatchingUnit() {
        List<VehicleType> requirements = List.of(VehicleType.GBA);
        ProcessedUnit candidate = createProcessedUnit(unit1, VehicleType.GBA, 100);
        List<ProcessedUnit> candidates = List.of(candidate);
        TimeSlot timeSlot = TimeSlot.DAY;

        List<AssignmentProblemSolver.AssignedUnit> result = solver.findBestAssignment(requirements, candidates, timeSlot);

        assertEquals(1, result.size());
        assertEquals(candidate, result.getFirst().unit());
        assertEquals(VehicleType.GBA, result.getFirst().selectedType());
    }

    @Test
    void shouldSelectBestCandidateBasedOnDuration() {
        List<VehicleType> requirements = List.of(VehicleType.GBA);
        
        // Candidate 1: 100s travel + 10s dispatch = 110s
        ProcessedUnit candidate1 = createProcessedUnit(unit1, VehicleType.GBA, 100, 10);
        // Candidate 2: 50s travel + 10s dispatch = 60s (Better)
        ProcessedUnit candidate2 = createProcessedUnit(unit2, VehicleType.GBA, 50, 10);
        
        List<ProcessedUnit> candidates = List.of(candidate1, candidate2);
        TimeSlot timeSlot = TimeSlot.DAY;

        List<AssignmentProblemSolver.AssignedUnit> result = solver.findBestAssignment(requirements, candidates, timeSlot);

        assertEquals(1, result.size());
        assertEquals(candidate2, result.getFirst().unit());
    }

    @Test
    void shouldMaximizeFulfilledRequirements() {
        List<VehicleType> requirements = List.of(VehicleType.GBA, VehicleType.GCBA);
        
        ProcessedUnit candidate1 = createProcessedUnit(unit1, VehicleType.GBA, 100);
        ProcessedUnit candidate2 = createProcessedUnit(unit2, VehicleType.GCBA, 100);

        List<ProcessedUnit> candidates = List.of(candidate1, candidate2);
        TimeSlot timeSlot = TimeSlot.DAY;

        List<AssignmentProblemSolver.AssignedUnit> result = solver.findBestAssignment(requirements, candidates, timeSlot);

        assertEquals(2, result.size());

        boolean hasGBA = result.stream().anyMatch(au -> au.selectedType() == VehicleType.GBA);
        boolean hasGCBA = result.stream().anyMatch(au -> au.selectedType() == VehicleType.GCBA);
        assertTrue(hasGBA);
        assertTrue(hasGCBA);
    }

    @Test
    void shouldHandleOneUnitMultipleCapabilitiesButUsedOnce() {
        List<VehicleType> requirements = List.of(VehicleType.GBA, VehicleType.GCBA);

        ProcessedUnit candidate1 = createProcessedUnit(unit1, Map.of(1, VehicleType.GBA, 2, VehicleType.GCBA), 100, 0);
        
        List<ProcessedUnit> candidates = List.of(candidate1);
        TimeSlot timeSlot = TimeSlot.DAY;

        List<AssignmentProblemSolver.AssignedUnit> result = solver.findBestAssignment(requirements, candidates, timeSlot);

        assertEquals(1, result.size());
    }

    @Test
    void shouldPrioritizeFulfillmentOverLowCost() {
        // Complex Scenario:
        // Requirements: GBA, GCBA, SD
        // Unit 1 (Cost 100): GBA only
        // Unit 2 (Cost 10): GBA, GCBA
        // Unit 3 (Cost 10): GCBA, SD
        //
        // Greedy/Wrong Approach:
        // - Pick Unit 2 for GBA (Cost 10) -> Cheapest GBA
        // - Pick Unit 3 for GCBA (Cost 10) -> Cheapest GCBA
        // - Result: GBA filled, GCBA filled. SD UNFILLED (Unit 3 used, Unit 1 can't do SD).
        // - Total Cost: 20. Fulfilled: 2.
        //
        // Correct Approach (Hungarian with Penalties):
        // - Unit 1 -> GBA (Cost 100)
        // - Unit 2 -> GCBA (Cost 10)
        // - Unit 3 -> SD (Cost 10)
        // - Result: All 3 Filled.
        // - Total Cost: 120. Fulfilled: 3.

        List<VehicleType> requirements = List.of(VehicleType.GBA, VehicleType.GCBA, VehicleType.SD);

        ProcessedUnit u1 = createProcessedUnit(mockUnit("Unit1"), VehicleType.GBA, 100);
        ProcessedUnit u2 = createProcessedUnit(mockUnit("Unit2"), Map.of(1, VehicleType.GBA, 2, VehicleType.GCBA), 10, 0);
        ProcessedUnit u3 = createProcessedUnit(mockUnit("Unit3"), Map.of(1, VehicleType.GCBA, 2, VehicleType.SD), 10, 0);

        List<ProcessedUnit> candidates = List.of(u1, u2, u3);
        TimeSlot timeSlot = TimeSlot.DAY;

        List<AssignmentProblemSolver.AssignedUnit> result = solver.findBestAssignment(requirements, candidates, timeSlot);

        assertEquals(3, result.size(), "Should fulfill all requirements even if it costs more");

        assertAssignment(result, "Unit1", VehicleType.GBA);
        assertAssignment(result, "Unit2", VehicleType.GCBA);
        assertAssignment(result, "Unit3", VehicleType.SD);
    }

    private void assertAssignment(List<AssignmentProblemSolver.AssignedUnit> results, String unitName, VehicleType type) {
        boolean match = results.stream()
                .anyMatch(a -> a.unit().unit().getName().equals(unitName) && a.selectedType() == type);
        assertTrue(match, "Expected " + unitName + " to be assigned to " + type);
    }

    private Unit mockUnit(String name) {
        Unit u = mock(Unit.class);
        when(u.getName()).thenReturn(name);
        return u;
    }

    private ProcessedUnit createProcessedUnit(Unit unit, VehicleType type, int travelSeconds) {
        return createProcessedUnit(unit, type, travelSeconds, 0);
    }
    
    private ProcessedUnit createProcessedUnit(Unit unit, VehicleType type, int travelSeconds, int dispatchSeconds) {
        return createProcessedUnit(unit, Map.of(1, type), travelSeconds, dispatchSeconds);
    }

    private ProcessedUnit createProcessedUnit(Unit unit, Map<Integer, VehicleType> types, int travelSeconds, int dispatchSeconds) {
        UnitStatistics stats = mock(UnitStatistics.class);
        UnitStatisticsDispatchEstimation estimation = new UnitStatisticsDispatchEstimation(TimeSlot.DAY, dispatchSeconds);
        lenient().when(stats.getOrDefaultDispatchEstimation(any(TimeSlot.class))).thenReturn(estimation);

        return new ProcessedUnit(
                unit,
                Duration.ofSeconds(travelSeconds),
                stats,
                types
        );
    }
}
