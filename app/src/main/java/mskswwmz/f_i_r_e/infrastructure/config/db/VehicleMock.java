package mskswwmz.f_i_r_e.infrastructure.config.db;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.util.ArrayList;

import mskswwmz.f_i_r_e.app.entities.AppVehicle;
import mskswwmz.f_i_r_e.businness.value.VehicleOffroadCapability;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

@UtilityClass
public class VehicleMock {
    public ArrayList<AppVehicle> getMockedVehicles() {
        val mockedVehicles = new ArrayList<AppVehicle>();

        mockedVehicles.add(new AppVehicle(1, VehicleType.GLBA, VehicleOffroadCapability.URBAN));      // ceradz
        mockedVehicles.add(new AppVehicle(2, VehicleType.GCBA, VehicleOffroadCapability.CROSSROAD));  // ceradz
        mockedVehicles.add(new AppVehicle(3, VehicleType.GBA, VehicleOffroadCapability.URBAN));       // duszniki
        mockedVehicles.add(new AppVehicle(4, VehicleType.GBA, VehicleOffroadCapability.CROSSROAD));   // duszniki
        mockedVehicles.add(new AppVehicle(5, VehicleType.SLRt, VehicleOffroadCapability.URBAN));      // duszniki
        mockedVehicles.add(new AppVehicle(6, VehicleType.GCBA, VehicleOffroadCapability.URBAN));      // bytyn
        mockedVehicles.add(new AppVehicle(7, VehicleType.GBA, VehicleOffroadCapability.URBAN));       // bytyn
        mockedVehicles.add(new AppVehicle(8, VehicleType.GBA, VehicleOffroadCapability.CROSSROAD));   // podrzewie
        mockedVehicles.add(new AppVehicle(9, VehicleType.SLRt, VehicleOffroadCapability.URBAN));      // podrzewie

        return mockedVehicles;
    }
}