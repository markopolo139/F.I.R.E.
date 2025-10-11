package mskswwmz.f_i_r_e.app.mocks;

import lombok.experimental.UtilityClass;
import lombok.val;
import mskswwmz.f_i_r_e.app.persistence.entities.Firefighter;
import mskswwmz.f_i_r_e.app.persistence.entities.Unit;
import mskswwmz.f_i_r_e.app.persistence.entities.Vehicle;

import java.util.ArrayList;

@UtilityClass
public class UnitMock {
    public ArrayList<Unit> getMockedUnits() {
        val mockedUnits = new ArrayList<Unit>();
        val mockedVehicles = VehicleMock.getMockedVehicles();
        val mockedFirefighters = FirefighterMock.getMockedFirefighters();

        val unit1 = new Unit(1, "OSP Ceradz Dolny", "Ceradz Dolny, Powstancow Wielkopolskich 8, 64-553", null, null, null);
        unit1.addVehicle(mockedVehicles.get(0));
        unit1.addVehicle(mockedVehicles.get(1));
        for (int i = 0; i < 10; i++) {
            unit1.addFirefighter(mockedFirefighters.get(i));
        }
        mockedUnits.add(unit1);

        val unit2 = new Unit(2, "OSP Duszniki", "Duszniki, Swietego Floriana 5, 64-550", null, null, null);
        unit2.addVehicle(mockedVehicles.get(2));
        unit2.addVehicle(mockedVehicles.get(3));
        unit2.addVehicle(mockedVehicles.get(4));
        for (int i = 10; i < 20; i++) {
            unit2.addFirefighter(mockedFirefighters.get(i));
        }
        mockedUnits.add(unit2);

        val unit3 = new Unit(3, "OSP Bytyn", "Bytyn, Lipowa 7, 64-542", null, null, null);
        unit3.addVehicle(mockedVehicles.get(5));
        unit3.addVehicle(mockedVehicles.get(6));
        for (int i = 20; i < 30; i++) {
            unit3.addFirefighter(mockedFirefighters.get(i));
        }
        mockedUnits.add(unit3);

        val unit4 = new Unit(4, "OSP Podrzewie", "Podrzewie, Dluga 41, 64-541", null, null, null);
        unit4.addVehicle(mockedVehicles.get(7));
        unit4.addVehicle(mockedVehicles.get(8));
        for (int i = 30; i < 40; i++) {
            unit4.addFirefighter(mockedFirefighters.get(i));
        }
        mockedUnits.add(unit4);
        
        
        return mockedUnits;
    }
}