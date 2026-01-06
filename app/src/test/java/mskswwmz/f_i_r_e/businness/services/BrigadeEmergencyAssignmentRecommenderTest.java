package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import mskswwmz.f_i_r_e.businness.entities.ProcessedReport;
import mskswwmz.f_i_r_e.businness.entities.UnitStatistics;
import mskswwmz.f_i_r_e.businness.entities.UnitStatisticsDispatchEstimation;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@FieldDefaults(level = AccessLevel.PRIVATE)
@ExtendWith(MockitoExtension.class)
class BrigadeEmergencyAssignmentRecommenderTest {

    BrigadeEmergencyAssignmentRecommender brigadeEmergencyAssignmentRecommender;

    @BeforeEach
    void setUp() {
        brigadeEmergencyAssignmentRecommender = new BrigadeEmergencyAssignmentRecommender();
    }

    @Mock
    ProcessedReport mockedProcessedReport;

    @Test
    void testGetUnitsRankingForReport_ShouldReturnTop3SortedByTime() {
        val unitSlowest = mock(ProcessedUnit.class);
        when(unitSlowest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(100)); // Eduroam speed
        when(unitSlowest.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val unitSlow = mock(ProcessedUnit.class);
        when(unitSlow.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(50)); // Internet Explorer speed
        when(unitSlow.vehicleTypesWithVehicleId()).thenReturn(Map.of(2, VehicleType.GBA));
        when(unitSlow.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val unitFast = mock(ProcessedUnit.class); // Mbappé speed
        when(unitFast.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(15));
        when(unitFast.vehicleTypesWithVehicleId()).thenReturn(Map.of(3, VehicleType.GBA));
        when(unitFast.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val unitFastest = mock(ProcessedUnit.class); // Kacper Błoński's 💧 speed
        when(unitFastest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));
        when(unitFastest.vehicleTypesWithVehicleId()).thenReturn(Map.of(4, VehicleType.GBA));
        when(unitFastest.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val processedUnits = List.of(unitSlowest, unitFast, unitSlow, unitFastest);
        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(List.of(VehicleType.GBA, VehicleType.GBA, VehicleType.GBA), processedUnits, TimeSlot.DAY, false);

        assertNotNull(result);
        assertEquals(3, result.ranking().size());
        assertEquals(unitFastest, result.ranking().get(0).processedUnit());
        assertEquals(unitFast, result.ranking().get(1).processedUnit());
        assertEquals(unitSlow, result.ranking().get(2).processedUnit());
    }

    @Test
    void testGetUnitsRankingForReport_ShouldReturnTop3SortedByTimeOnlyForUnitsWithRequiredVehicleType() {
        val unitSlowest = mock(ProcessedUnit.class);
        when(unitSlowest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(100)); // Eduroam speed
        when(unitSlowest.vehicleTypesWithVehicleId()).thenReturn(Map.of(1, VehicleType.GBA));
        when(unitSlowest.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val unitSlow = mock(ProcessedUnit.class);
        when(unitSlow.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(50)); // Internet Explorer speed
        when(unitSlow.vehicleTypesWithVehicleId()).thenReturn(Map.of(2, VehicleType.GBA));
        when(unitSlow.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val unitFast = mock(ProcessedUnit.class); // Mbappé speed
        when(unitFast.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(15));
        when(unitFast.vehicleTypesWithVehicleId()).thenReturn(Map.of(3, VehicleType.GBA));
        when(unitFast.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val unitFastest = mock(ProcessedUnit.class); // Kacper Błoński's 💧 speed
        when(unitFastest.vehicleTypesWithVehicleId()).thenReturn(Map.of(4, VehicleType.SD));
        when(unitFastest.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val processedUnits = List.of(unitSlowest, unitFast, unitSlow, unitFastest);
        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(List.of(VehicleType.GBA, VehicleType.GBA, VehicleType.GBA), processedUnits, TimeSlot.DAY, false);

        assertNotNull(result);
        assertEquals(3, result.ranking().size());
        assertEquals(unitFast, result.ranking().get(0).processedUnit());
        assertEquals(unitSlow, result.ranking().get(1).processedUnit());
        assertEquals(unitSlowest, result.ranking().get(2).processedUnit());
    }

    @Test
    void testGetUnitsRankingForReport_ShouldReturnUnitWithAllRequiredVehicleTypes() {
        val unitSlowest = mock(ProcessedUnit.class);
        when(unitSlowest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(100)); // Eduroam speed
        when(unitSlowest.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val unitSlow = mock(ProcessedUnit.class);
        when(unitSlow.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(50)); // Internet Explorer speed
        when(unitSlow.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val unitFast = mock(ProcessedUnit.class); // Mbappé speed
        when(unitFast.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(15));
        when(unitFast.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val unitFastest = mock(ProcessedUnit.class); // Kacper Błoński's 💧 speed
        when(unitFastest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));
        when(unitFastest.vehicleTypesWithVehicleId()).thenReturn(Map.of(4, VehicleType.SD, 2, VehicleType.GBA));
        when(unitFastest.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val processedUnits = List.of(unitSlowest, unitFast, unitSlow, unitFastest);
        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(List.of(VehicleType.GBA, VehicleType.SD), processedUnits, TimeSlot.DAY, false);

        assertNotNull(result);
        assertEquals(1, result.ranking().size());
        assertEquals(unitFastest, result.ranking().getFirst().processedUnit());
    }

    @Test
    void testGetUnitsRankingForReport_CheckInclusionOfDispatchTime() {
        val unitSlowestWithoutDispatch = new ProcessedUnit(null, Duration.ofSeconds(100), new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 10))), Map.of(1, VehicleType.GBA));
        val unitSlow = new ProcessedUnit(null, Duration.ofSeconds(50), new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 100))), Map.of(2, VehicleType.GBA));
        val unitFast = new ProcessedUnit(null, Duration.ofSeconds(15), new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 110))), Map.of(1, VehicleType.GBA));
        val unitFastest = new ProcessedUnit(null, Duration.ofSeconds(10), new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 110))), Map.of(1, VehicleType.GBA));

        val processedUnits = List.of(unitSlowestWithoutDispatch, unitFast, unitSlow, unitFastest);
        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(List.of(VehicleType.GBA, VehicleType.GBA, VehicleType.GBA), processedUnits, TimeSlot.DAY, false);

        assertNotNull(result);
        assertEquals(3, result.ranking().size());
        assertEquals(unitSlowestWithoutDispatch, result.ranking().get(0).processedUnit());
        assertEquals(unitFastest, result.ranking().get(1).processedUnit());
        assertEquals(unitFast, result.ranking().get(2).processedUnit());
    }

    @Test
    void testGetUnitsRankingForReport_ShouldIncludeFirstUnit() {
        val unitSlowest = mock(ProcessedUnit.class);
        when(unitSlowest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(100)); // Eduroam speed
        when(unitSlowest.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val unitSlow = mock(ProcessedUnit.class);
        when(unitSlow.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(50)); // Internet Explorer speed
        when(unitSlow.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val unitFast = mock(ProcessedUnit.class); // Mbappé speed
        when(unitFast.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(15));
        when(unitFast.vehicleTypesWithVehicleId()).thenReturn(Map.of(1, VehicleType.SD, 2, VehicleType.GBA));
        when(unitFast.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val unitFastest = mock(ProcessedUnit.class); // Kacper Błoński's 💧 speed
        when(unitFastest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));
        when(unitFastest.vehicleTypesWithVehicleId()).thenReturn(Map.of(4, VehicleType.GCBA));
        when(unitFastest.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));


        val processedUnits = List.of(unitSlowest, unitFast, unitSlow, unitFastest);
        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(List.of(VehicleType.GBA, VehicleType.SD), processedUnits, TimeSlot.DAY, true);

        assertNotNull(result);
        assertEquals(2, result.ranking().size());
        assertEquals(unitFastest, result.ranking().getFirst().processedUnit());
        assertEquals(unitFast, result.ranking().get(1).processedUnit());
    }

    @Test
    void testComplexAssignmentWithProblemSolver() {
        val unit1 = mock(ProcessedUnit.class);
        when(unit1.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(100));
        when(unit1.vehicleTypesWithVehicleId()).thenReturn(Map.of(1, VehicleType.GBA));
        lenient().when(unit1.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val unit2 = mock(ProcessedUnit.class);
        when(unit2.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));
        when(unit2.vehicleTypesWithVehicleId()).thenReturn(Map.of(1, VehicleType.GBA, 2, VehicleType.GCBA));
        lenient().when(unit2.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val unit3 = mock(ProcessedUnit.class);
        when(unit3.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));
        when(unit3.vehicleTypesWithVehicleId()).thenReturn(Map.of(1, VehicleType.GCBA, 2, VehicleType.SD));
        lenient().when(unit3.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val processedUnits = List.of(unit1, unit2, unit3);
        val requirements = List.of(VehicleType.GBA, VehicleType.GCBA, VehicleType.SD);

        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(requirements, processedUnits, TimeSlot.DAY, true);

        assertNotNull(result);
        assertEquals(3, result.ranking().size(), "Should find assignments for all 3 requirements");
        
        assertEquals(unit2, result.ranking().get(0).processedUnit());
        assertEquals(VehicleType.GCBA, result.ranking().get(0).selectedVehicle());
        assertEquals(unit3, result.ranking().get(1).processedUnit());
        assertEquals(VehicleType.SD, result.ranking().get(1).selectedVehicle());
        assertEquals(unit1, result.ranking().get(2).processedUnit());
        assertEquals(VehicleType.GBA, result.ranking().get(2).selectedVehicle());
    }

    @Test
    void testPrefixMatching_ShouldMatchGBAtoGBARt() {
        val unit = mock(ProcessedUnit.class);
        when(unit.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));
        when(unit.vehicleTypesWithVehicleId()).thenReturn(Map.of(1, VehicleType.GBARt));
        when(unit.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val processedUnits = List.of(unit);
        val requirements = List.of(VehicleType.GBA);

        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(requirements, processedUnits, TimeSlot.DAY, false);

        assertNotNull(result);
        assertEquals(1, result.ranking().size());
        assertEquals(unit, result.ranking().get(0).processedUnit());
        assertEquals(VehicleType.GBARt, result.ranking().get(0).selectedVehicle());
        assertTrue(result.ranking().get(0).explanation().getCoveredVehicles().contains(VehicleType.GBARt));
    }

    @Test
    void testExactMatchPriority_ShouldMatchGBAWhenBothGBAAndGBARtArePresent() {
        val unit = mock(ProcessedUnit.class);
        when(unit.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));
        // Unit has both GBA and GBARt. Requirement is GBA. Should pick GBA.
        when(unit.vehicleTypesWithVehicleId()).thenReturn(Map.of(1, VehicleType.GBARt, 2, VehicleType.GBA));
        when(unit.unitStatistics()).thenReturn(new UnitStatistics(List.of(new UnitStatisticsDispatchEstimation(TimeSlot.DAY, 0))));

        val processedUnits = List.of(unit);
        val requirements = List.of(VehicleType.GBA);

        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(requirements, processedUnits, TimeSlot.DAY, false);

        assertNotNull(result);
        assertEquals(1, result.ranking().size());
        assertEquals(unit, result.ranking().get(0).processedUnit());
        assertEquals(VehicleType.GBA, result.ranking().get(0).selectedVehicle());
        assertTrue(result.ranking().get(0).explanation().getCoveredVehicles().contains(VehicleType.GBA));
    }
}