package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import mskswwmz.f_i_r_e.app.mocks.VehicleMock;
import mskswwmz.f_i_r_e.app.persistence.repositories.VehicleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@FieldDefaults(level = AccessLevel.PRIVATE)
@ExtendWith(MockitoExtension.class)
class UnitServiceTest {
    @Mock
    VehicleRepository vehicleRepository;

    @InjectMocks
    UnitService unitService;

    @Test
    void testGetAvailableVehicles() {
        val vehicles = VehicleMock.getMockedVehicles();

        when(vehicleRepository.findByUnitId(1)).thenReturn(vehicles);

        val result = unitService.getAvailableVehicles(1);

        assertEquals(vehicles.size(), result.size());

        for (val vehicle : vehicles) {
            assertEquals(
                    vehicle.getType(),
                    result.get(vehicle.getId()),
                    "Wrong mapping for vehicle with id: " + vehicle.getId()
            );
        }

        verify(vehicleRepository, times(1)).findByUnitId(1);
        verifyNoMoreInteractions(vehicleRepository);
    }
}
