package mskswwmz.f_i_r_e.app.services;

import mskswwmz.f_i_r_e.app.persistence.entities.Vehicle;
import mskswwmz.f_i_r_e.app.persistence.repositories.VehicleRepository;
import mskswwmz.f_i_r_e.businness.value.VehicleType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UnitServiceTest {
    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private UnitService unitService;

    @Test
    void testGetAvailableVehicleTypes() {
        List<Vehicle> vehicles = List.of(
            new Vehicle(null, VehicleType.GBA, null),
            new Vehicle(null, VehicleType.SRw, null),
            new Vehicle(null, VehicleType.GBA, null) // Duplicated type
        );

        when(vehicleRepository.findByUnitId(1)).thenReturn(vehicles);

        List<VehicleType> result = unitService.getAvailableVehicleTypes(1);

        assertEquals(2, result.size());
        assertEquals(List.of(VehicleType.GBA, VehicleType.SRw), result);

        verify(vehicleRepository, times(1)).findByUnitId(1);
    }
}
