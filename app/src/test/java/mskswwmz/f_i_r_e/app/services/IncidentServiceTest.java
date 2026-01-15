package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.val;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppIncidentDeployment;
import mskswwmz.f_i_r_e.businness.services.IncidentService;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;

import static org.junit.jupiter.api.Assertions.*;
import static mskswwmz.f_i_r_e.infrastructure.config.db.IncidentMock.*;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
class IncidentServiceTest {
    IncidentService incidentService = new IncidentService();

    @NonFinal List<AppIncidentDeployment> incidentDeployments;

    @BeforeEach
    void setUp() {
        incidentDeployments = getMockedIncidents().get(3).getDeployments().stream().map(AppIncidentDeployment.class::cast).toList();
    }

    @Test
    void testCalculateAllUnitsDispatchEstimations_AverageProperlyComputed() {
        val year = 2025;
        val month = 1;
        val day = 1;

        val firstDeployment = incidentDeployments.stream().findFirst().orElseThrow();
        val vehicles = firstDeployment.getDeployedVehicles();

        val incidentDeployment = firstDeployment
                .withAlertTime(LocalDateTime.of(year, month, day, 23, 57))
                .withDeployedVehicles(
                        List.of(
                                vehicles.get(0).withDepartureTime(LocalDateTime.of(year, month, day, 23, 59, 34)), // 154 sec
                                vehicles.get(1).withDepartureTime(LocalDateTime.of(year, month, day + 1, 0, 1, 59)) // 299 sec
                        )
                );
        // 299 + 154 = 453
        // 453 / 2 ~ 227

        val resultUnits = incidentService.calculateAllUnitsDispatchEstimations(
                List.of(incidentDeployment)
        );
        var unit = resultUnits.iterator().next();
        var stats = unit.getOrCreateStatistics();
        var timeSlot = TimeSlot.NIGHT;

        var dispatchEstimation = stats.getOrDefaultDispatchEstimation(timeSlot);

        assertEquals(227, dispatchEstimation.getSeconds());
        assertEquals(timeSlot, dispatchEstimation.getTimeSlot());
    }

}