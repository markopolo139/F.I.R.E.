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
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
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

        val unitSlow = mock(ProcessedUnit.class);
        when(unitSlow.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(50)); // Internet Explorer speed
        when(unitSlow.vehicleTypesWithVehicleId()).thenReturn(Map.of(2, VehicleType.GBA));


        val unitFast = mock(ProcessedUnit.class); // Mbappé speed
        when(unitFast.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(15));
        when(unitFast.vehicleTypesWithVehicleId()).thenReturn(Map.of(3, VehicleType.GBA));


        val unitFastest = mock(ProcessedUnit.class); // Kacper Błoński's 💧 speed
        when(unitFastest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));
        when(unitFastest.vehicleTypesWithVehicleId()).thenReturn(Map.of(4, VehicleType.GBA));


        val processedUnits = List.of(unitSlowest, unitFast, unitSlow, unitFastest);
        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(List.of(VehicleType.GBA, VehicleType.GBA, VehicleType.GBA), processedUnits);

        assertNotNull(result);
        assertEquals(3, result.ranking().size());
        assertEquals(unitFastest, result.ranking().get(0));
        assertEquals(unitFast, result.ranking().get(1));
        assertEquals(unitSlow, result.ranking().get(2));
    }

    @Test
    void testGetUnitsRankingForReport_ShouldReturnTop3SortedByTimeOnlyForUnitsWithRequiredVehicleType() {
        val unitSlowest = mock(ProcessedUnit.class);
        when(unitSlowest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(100)); // Eduroam speed
        when(unitSlowest.vehicleTypesWithVehicleId()).thenReturn(Map.of(1, VehicleType.GBA));

        val unitSlow = mock(ProcessedUnit.class);
        when(unitSlow.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(50)); // Internet Explorer speed
        when(unitSlow.vehicleTypesWithVehicleId()).thenReturn(Map.of(2, VehicleType.GBA));


        val unitFast = mock(ProcessedUnit.class); // Mbappé speed
        when(unitFast.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(15));
        when(unitFast.vehicleTypesWithVehicleId()).thenReturn(Map.of(3, VehicleType.GBA));


        val unitFastest = mock(ProcessedUnit.class); // Kacper Błoński's 💧 speed
        when(unitFastest.vehicleTypesWithVehicleId()).thenReturn(Map.of(4, VehicleType.SD));


        val processedUnits = List.of(unitSlowest, unitFast, unitSlow, unitFastest);
        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(List.of(VehicleType.GBA, VehicleType.GBA, VehicleType.GBA), processedUnits);

        assertNotNull(result);
        assertEquals(3, result.ranking().size());
        assertEquals(unitFast, result.ranking().get(0));
        assertEquals(unitSlow, result.ranking().get(1));
        assertEquals(unitSlowest, result.ranking().get(2));
    }

    @Test
    void testGetUnitsRankingForReport_ShouldReturnUnitWithAllRequiredVehicleTypes() {
        val unitSlowest = mock(ProcessedUnit.class);
        when(unitSlowest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(100)); // Eduroam speed

        val unitSlow = mock(ProcessedUnit.class);
        when(unitSlow.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(50)); // Internet Explorer speed


        val unitFast = mock(ProcessedUnit.class); // Mbappé speed
        when(unitFast.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(15));

        val unitFastest = mock(ProcessedUnit.class); // Kacper Błoński's 💧 speed
        when(unitFastest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));
        when(unitFastest.vehicleTypesWithVehicleId()).thenReturn(Map.of(4, VehicleType.SD, 2, VehicleType.GBA));


        val processedUnits = List.of(unitSlowest, unitFast, unitSlow, unitFastest);
        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(List.of(VehicleType.GBA, VehicleType.SD), processedUnits);

        assertNotNull(result);
        assertEquals(1, result.ranking().size());
        assertEquals(unitFastest, result.ranking().getFirst());
    }
}