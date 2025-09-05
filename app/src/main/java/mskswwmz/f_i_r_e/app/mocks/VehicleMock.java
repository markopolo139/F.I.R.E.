package mskswwmz.f_i_r_e.app.mocks;

import mskswwmz.f_i_r_e.app.persistence.entities.Vehicle;
import mskswwmz.f_i_r_e.businness.value.VehicleOffroadCapability;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

import java.util.HashSet;
import java.util.Set;

public class VehicleMock {
    public static Set<Vehicle> getMockedVehicles() {
        Set<Vehicle> mockedVehicles = new HashSet();

         Vehicle vehicle1 = new Vehicle(
                 1, null, VehicleType.GLBA, VehicleOffroadCapability.URBAN);
    }
}