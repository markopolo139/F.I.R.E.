package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.Incident;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.IncidentDeployment;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.Unit;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.IncidentDeploymentJPARepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.IncidentJPARepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.UnitJPARepository;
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
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@FieldDefaults(level = AccessLevel.PRIVATE)
@ExtendWith(MockitoExtension.class)
class IncidentServiceTest {
    @Mock
    IncidentJPARepository incidentRepository;

    @Mock
    UnitJPARepository unitRepository;

    @Mock
    IncidentDeploymentJPARepository incidentDeploymentRepository;

    @InjectMocks
    IncidentService incidentService;

    @Captor
    ArgumentCaptor<Iterable<Unit>> captorUnits;

    Incident incident;
    Set<IncidentDeployment> incidentDeployments;

    @BeforeEach
    void setUp() {
        incident = IncidentMock.getMockedIncidents().get(3); // Incident with 2 IncidentDeployments each with 2 vehicles

        incidentDeployments = incident.getDeployments();
    }

    @Test
    void testCalculateAllUnitsDispatchEstimations_AlgorithmFinishedWithoutErrors() {
        when(incidentDeploymentRepository.findAllWithUnitStatistics())
                .thenReturn(incidentDeployments.stream().toList());

        incidentService.calculateAllUnitsDispatchEstimations();

        verify(incidentDeploymentRepository, times(1)).findAllWithUnitStatistics();
        verify(unitRepository, times(1)).saveAll(captorUnits.capture());

        verifyNoMoreInteractions(unitRepository, incidentDeploymentRepository, incidentRepository);
    }


    @Test
    void testCalculateAllUnitsDispatchEstimations_AverageProperlyComputed() {
        when(incidentDeploymentRepository.findAllWithUnitStatistics())
                .thenReturn(incidentDeployments.stream().toList());

        val year = 2025;
        val month = 1;
        val day = 1;

        var incidentDeployment = incidentDeployments.stream().findFirst().orElseThrow();

        incidentDeployment.setAlertTime(LocalDateTime.of(year, month, day, 23, 57));

        var vehicles = incidentDeployment.getDeployedVehicles().stream().toList();
        vehicles.get(0).setDepartureTime(LocalDateTime.of(year, month, day, 23, 59, 34)); // 154 sec
        vehicles.get(1).setDepartureTime(LocalDateTime.of(year, month, day + 1, 0, 1, 59)); // 299 sec
//        299 + 154 = 453
//        453 / 2 ~ 227

        incidentService.calculateAllUnitsDispatchEstimations();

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
