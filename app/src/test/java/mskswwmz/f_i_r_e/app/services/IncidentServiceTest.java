package mskswwmz.f_i_r_e.app.services;

import mskswwmz.f_i_r_e.app.mocks.IncidentMock;
import mskswwmz.f_i_r_e.app.persistence.entities.*;
import mskswwmz.f_i_r_e.app.persistence.repositories.IncidentDeploymentRepository;
import mskswwmz.f_i_r_e.app.persistence.repositories.IncidentRepository;
import mskswwmz.f_i_r_e.app.persistence.repositories.UnitRepository;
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
import java.time.LocalTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IncidentServiceTest {
    @Mock
    private IncidentRepository incidentRepository;

    @Mock
    private UnitRepository unitRepository;

    @Mock
    private IncidentDeploymentRepository incidentDeploymentRepository;

    @InjectMocks
    private IncidentService incidentService;

    @Captor
    private ArgumentCaptor<Iterable<Unit>> captorUnits;

    private Incident incident;
    private Set<IncidentDeployment> incidentDeployments;

    @BeforeEach
    void setUp() {
        incident = IncidentMock.getMockedIncidents().get(3); // Incident with 2 IncidentDeployments each with 2 vehicles

        incidentDeployments = incident.getDeployments();
    }

    @Test
    void testCalculateEstimatedUnitsDispatchTime_AlgorithmFinishedWithoutErrors() {
        when(incidentDeploymentRepository.findAllByIncidentIdWithUnitStatistics(4))
                .thenReturn(incidentDeployments.stream().toList());

        incidentService.onAfterCreate(incident);

        verify(incidentDeploymentRepository, times(1)).findAllByIncidentIdWithUnitStatistics(4);
        verify(unitRepository, times(1)).saveAll(captorUnits.capture());

        verifyNoMoreInteractions(unitRepository, incidentDeploymentRepository, incidentRepository);
    }


    @Test
    void testCalculateEstimatedUnitsDispatchTime_AverageProperlyComputed() {
        when(incidentDeploymentRepository.findAllByIncidentIdWithUnitStatistics(4))
                .thenReturn(incidentDeployments.stream().toList());

        final var year = 2025;
        final var month = 1;
        final var day = 1;

        var incidentDeployment = incidentDeployments.stream().findFirst().orElseThrow();

        incidentDeployment.setAlertTime(LocalDateTime.of(year, month, day, 23, 57));

        var vehicles = incidentDeployment.getDeployedVehicles().stream().toList();
        vehicles.get(0).setDepartureTime(LocalDateTime.of(year, month, day, 23, 59, 34)); // 154 sec
        vehicles.get(1).setDepartureTime(LocalDateTime.of(year, month, day + 1, 0, 1, 59)); // 299 sec
//        299 + 154 = 453
//        453 / 2 ~ 227

        incidentService.onAfterCreate(incident);

        verify(unitRepository).saveAll(captorUnits.capture());
        var savedUnits = captorUnits.getValue();

        var unit = savedUnits.iterator().next();
        var stats = unit.getOrCreateStatistics();
        var timeSlot = TimeSlot.fromTime(LocalTime.of(23, 57));

        var dispatchEstimation = stats.getOrCreateDispatchEstimation(timeSlot);

        assertEquals(227, dispatchEstimation.getSeconds());
        assertEquals(TimeSlot.NIGHT, dispatchEstimation.getTimeSlot());
    }
}
