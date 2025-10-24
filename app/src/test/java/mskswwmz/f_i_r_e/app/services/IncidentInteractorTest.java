package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import mskswwmz.f_i_r_e.app.entities.AppIncident;
import mskswwmz.f_i_r_e.app.entities.AppIncidentDeployment;
import mskswwmz.f_i_r_e.app.entities.AppUnit;
import mskswwmz.f_i_r_e.app.services.repositories.IncidentDeploymentRepository;
import mskswwmz.f_i_r_e.app.services.repositories.IncidentRepository;
import mskswwmz.f_i_r_e.app.services.repositories.UnitRepository;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@FieldDefaults(level = AccessLevel.PRIVATE)
@ExtendWith(MockitoExtension.class)
class IncidentInteractorTest {
    @Mock
    IncidentRepository incidentRepository;

    @Mock
    UnitRepository unitRepository;

    @Mock
    IncidentDeploymentRepository incidentDeploymentRepository;

    @InjectMocks
    IncidentInteractor incidentInteractor;

    @Captor
    ArgumentCaptor<Collection<AppUnit>> captorUnits;

    AppIncident incident;
    List<AppIncidentDeployment> incidentDeployments;

    @BeforeEach
    void setUp() {
        incident = IncidentMock.getMockedIncidents().get(3); // Incident with 2 IncidentDeployments each with 2 vehicles
        incidentDeployments = incident.getDeployments().stream().map(AppIncidentDeployment.class::cast).toList();
    }

    @Test
    void testCalculateAllUnitsDispatchEstimations_AlgorithmFinishedWithoutErrors() {
        when(incidentDeploymentRepository.getAllWithUnitStatistics())
                .thenReturn(incidentDeployments.stream().toList());

        incidentInteractor.calculateAllUnitsDispatchEstimations();

        verify(incidentDeploymentRepository, times(1)).getAllWithUnitStatistics();
        verify(unitRepository, times(1)).saveAll(captorUnits.capture());

        verifyNoMoreInteractions(unitRepository, incidentDeploymentRepository, incidentRepository);
    }


    @Test
    void testCalculateAllUnitsDispatchEstimations_AverageProperlyComputed() {
        when(incidentDeploymentRepository.getAllWithUnitStatistics())
                .thenReturn(incidentDeployments.stream().toList());

        val year = 2025;
        val month = 1;
        val day = 1;

        var incidentDeployment = incidentDeployments.stream().findFirst().orElseThrow()
                .withAlertTime(LocalDateTime.of(year, month, day, 23, 57));

        var vehicles = incidentDeployment.getDeployedVehicles().stream().toList();
        vehicles = List.of(
                vehicles.get(0).withDepartureTime(LocalDateTime.of(year, month, day, 23, 59, 34)), // 154 sec
                vehicles.get(1).withDepartureTime(LocalDateTime.of(year, month, day + 1, 0, 1, 59)) // 299 sec
        );
//        299 + 154 = 453
//        453 / 2 ~ 227

        incidentInteractor.calculateAllUnitsDispatchEstimations();

        verify(unitRepository).saveAll(captorUnits.capture());
        var savedUnits = captorUnits.getValue();

        var unit = savedUnits.iterator().next();
        var stats = unit.getOrCreateStatistics();
        var timeSlot = TimeSlot.NIGHT;

        var dispatchEstimation = stats.getOrCreateDispatchEstimation(timeSlot);

        assertEquals(227, dispatchEstimation.getSeconds());
        assertEquals(timeSlot, dispatchEstimation.getTimeSlot());
    }
}
