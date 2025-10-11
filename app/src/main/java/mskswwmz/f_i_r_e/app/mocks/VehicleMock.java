package mskswwmz.f_i_r_e.app.mocks;

import mskswwmz.f_i_r_e.app.persistence.entities.Vehicle;
import mskswwmz.f_i_r_e.businness.value.VehicleOffroadCapability;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

import java.util.ArrayList;

public class VehicleMock {
    public static ArrayList<Vehicle> getMockedVehicles() {
        ArrayList<Vehicle> mockedVehicles = new ArrayList<>();

        mockedVehicles.add(new Vehicle(1, null, VehicleType.GLBA, VehicleOffroadCapability.URBAN));      // ceradz
        mockedVehicles.add(new Vehicle(2, null, VehicleType.GCBA, VehicleOffroadCapability.CROSSROAD));  // ceradz
        mockedVehicles.add(new Vehicle(3, null, VehicleType.GBA, VehicleOffroadCapability.URBAN));       // duszniki
        mockedVehicles.add(new Vehicle(4, null, VehicleType.GBA, VehicleOffroadCapability.CROSSROAD));   // duszniki
        mockedVehicles.add(new Vehicle(5, null, VehicleType.SLRt, VehicleOffroadCapability.URBAN));      // duszniki
        mockedVehicles.add(new Vehicle(6, null, VehicleType.GCBA, VehicleOffroadCapability.URBAN));      // bytyn
        mockedVehicles.add(new Vehicle(7, null, VehicleType.GBA, VehicleOffroadCapability.URBAN));       // bytyn
        mockedVehicles.add(new Vehicle(8, null, VehicleType.GBA, VehicleOffroadCapability.CROSSROAD));   // podrzewie
        mockedVehicles.add(new Vehicle(9, null, VehicleType.SLRt, VehicleOffroadCapability.URBAN));      // podrzewie

        return mockedVehicles;
    }
}