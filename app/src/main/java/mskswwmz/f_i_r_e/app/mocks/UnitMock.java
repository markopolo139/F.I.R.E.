package mskswwmz.f_i_r_e.app.mocks;

import mskswwmz.f_i_r_e.app.persistence.entities.Firefighter;
import mskswwmz.f_i_r_e.app.persistence.entities.Unit;
import mskswwmz.f_i_r_e.app.persistence.entities.Vehicle;

import java.util.ArrayList;

public class UnitMock {
    public static ArrayList<Unit> getMockedUnits() {
        ArrayList<Unit> mockedUnits = new ArrayList<>();
        ArrayList<Vehicle> mockedVehicles = VehicleMock.getMockedVehicles();
        ArrayList<Firefighter> mockedFirefighters = FirefighterMock.getMockedFirefighters();

        Unit unit1 = new Unit(1, "OSP Ceradz Dolny", "Ceradz Dolny, Powstancow Wielkopolskich 8, 64-553", null, null, null);
        unit1.addVehicle(mockedVehicles.get(0));
        unit1.addVehicle(mockedVehicles.get(1));
        for (int i = 0; i < 10; i++) {
            unit1.addFirefighter(mockedFirefighters.get(i));
        }
        mockedUnits.add(unit1);

        Unit unit2 = new Unit(2, "OSP Duszniki", "Duszniki, Swietego Floriana 5, 64-550", null, null, null);
        unit2.addVehicle(mockedVehicles.get(2));
        unit2.addVehicle(mockedVehicles.get(3));
        unit2.addVehicle(mockedVehicles.get(4));
        for (int i = 10; i < 20; i++) {
            unit2.addFirefighter(mockedFirefighters.get(i));
        }
        mockedUnits.add(unit2);

        Unit unit3 = new Unit(3, "OSP Bytyn", "Bytyn, Lipowa 7, 64-542", null, null, null);
        unit3.addVehicle(mockedVehicles.get(5));
        unit3.addVehicle(mockedVehicles.get(6));
        for (int i = 20; i < 30; i++) {
            unit3.addFirefighter(mockedFirefighters.get(i));
        }
        mockedUnits.add(unit3);

        Unit unit4 = new Unit(4, "OSP Podrzewie", "Podrzewie, Dluga 41, 64-541", null, null, null);
        unit4.addVehicle(mockedVehicles.get(7));
        unit4.addVehicle(mockedVehicles.get(8));
        for (int i = 30; i < 40; i++) {
            unit4.addFirefighter(mockedFirefighters.get(i));
        }
        mockedUnits.add(unit4);
        
        
        return mockedUnits;
    }
}