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

import mskswwmz.f_i_r_e.businness.entities.ProcessedReport;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@FieldDefaults(level = AccessLevel.PRIVATE)
@ExtendWith(MockitoExtension.class)
class BrigadeEmergencyAssignmentRecommenderTest {

    BrigadeEmergencyAssignmentRecommender brigadeEmergencyAssignmentRecommender;
    
    @SuppressWarnings("FieldCanBeLocal")
    final int DEFAULT_TEST_RANKING_SIZE = 3;

    @BeforeEach
    void setUp() {
        brigadeEmergencyAssignmentRecommender = new BrigadeEmergencyAssignmentRecommender(DEFAULT_TEST_RANKING_SIZE);
    }

    @Mock
    ProcessedReport mockedProcessedReport;

    @Test
    void testGetUnitsRankingForReport_ShouldReturnTop3SortedByTime() {
        brigadeEmergencyAssignmentRecommender = new BrigadeEmergencyAssignmentRecommender(3);

        val unitSlowest = mock(ProcessedUnit.class);
        when(unitSlowest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(100)); // Eduroam speed

        val unitSlow = mock(ProcessedUnit.class);
        when(unitSlow.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(50)); // Internet Explorer speed

        val unitFast = mock(ProcessedUnit.class); // Mbappé speed
        when(unitFast.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(15));

        val unitFastest = mock(ProcessedUnit.class); // Kacper Błoński's 💧 speed
        when(unitFastest.estimatedTravelDuration()).thenReturn(Duration.ofSeconds(10));

        val processedUnits = List.of(unitSlowest, unitFast, unitSlow, unitFastest);
        val result = brigadeEmergencyAssignmentRecommender.getUnitsRankingForReport(mockedProcessedReport, processedUnits);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(unitFastest, result.get(0));
        assertEquals(unitFast, result.get(1));
        assertEquals(unitSlow, result.get(2));
    }
}