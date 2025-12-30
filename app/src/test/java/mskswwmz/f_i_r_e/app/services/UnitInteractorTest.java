package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mskswwmz.f_i_r_e.app.services.repositories.VehicleRepository;
import mskswwmz.f_i_r_e.infrastructure.config.db.VehicleMock;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@FieldDefaults(level = AccessLevel.PRIVATE)
@ExtendWith(MockitoExtension.class)
class UnitInteractorTest {
    @Mock
    VehicleRepository vehicleRepository;

    @InjectMocks
    UnitInteractor unitInteractor;

    @Test
    void testGetAvailableVehicles() {
        val vehicles = VehicleMock.getMockedVehicles();

        when(vehicleRepository.getByUnitId(1)).thenReturn(vehicles);

        val result = unitInteractor.getAvailableVehicles(1);

        assertEquals(vehicles.size(), result.size());

        for (val vehicle : vehicles) {
            assertEquals(
                    vehicle.getType(),
                    result.get(vehicle.getId()),
                    "Wrong mapping for vehicle with id: " + vehicle.getId()
            );
        }

        verify(vehicleRepository, times(1)).getByUnitId(1);
        verifyNoMoreInteractions(vehicleRepository);
    }
}
