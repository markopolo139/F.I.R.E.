package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.app.entities.AppIncident;
import mskswwmz.f_i_r_e.app.entities.AppIncidentDeployment;
import mskswwmz.f_i_r_e.app.services.repositories.IncidentDeploymentRepository;
import mskswwmz.f_i_r_e.app.services.repositories.IncidentRepository;
import mskswwmz.f_i_r_e.app.services.repositories.UnitRepository;
import mskswwmz.f_i_r_e.businness.entities.Unit;
import mskswwmz.f_i_r_e.businness.services.IncidentService;
import mskswwmz.f_i_r_e.infrastructure.config.db.IncidentMock;
import mskswwmz.f_i_r_e.infrastructure.config.db.UnitMock;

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

    @Mock
    IncidentService incidentService;

    @InjectMocks
    IncidentInteractor incidentInteractor;

    AppIncident incident;
    List<AppIncidentDeployment> incidentDeployments;

    @BeforeEach
    void setUp() {
        incident = IncidentMock.getMockedIncidents().get(3); // Incident with 2 IncidentDeployments each with 2 vehicles
        incidentDeployments = incident.getDeployments().stream().map(AppIncidentDeployment.class::cast).toList();
    }

    @Test
    void testCalculateAllUnitsDispatchEstimations_AlgorithmFinishedWithoutErrors() {
        val businessUnits = UnitMock.getMockedUnits().stream().map(Unit.class::cast).collect(Collectors.toSet());

        when(incidentDeploymentRepository.getAllWithUnitStatisticsForCalculatingStatistics())
                .thenReturn(incidentDeployments.stream().toList());

        when(incidentService.calculateAllUnitsDispatchEstimations(anyList())).thenReturn(businessUnits);

        incidentInteractor.calculateAllUnitsDispatchEstimations();

        verify(incidentDeploymentRepository, times(1)).getAllWithUnitStatisticsForCalculatingStatistics();
        verify(incidentService, times(1)).calculateAllUnitsDispatchEstimations(anyList());
        verify(unitRepository, times(1)).saveAll(
                argThat(it -> new HashSet<>(it).containsAll(UnitMock.getMockedUnits()))
        );

        verifyNoMoreInteractions(unitRepository, incidentDeploymentRepository, incidentRepository);
    }
}
