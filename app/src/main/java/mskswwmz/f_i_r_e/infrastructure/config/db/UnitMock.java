package mskswwmz.f_i_r_e.infrastructure.config.db;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.util.ArrayList;
import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppUnit;
import mskswwmz.f_i_r_e.businness.entities.Firefighter;

import static mskswwmz.f_i_r_e.infrastructure.config.db.IncidentMock.*;

@UtilityClass
public class UnitMock {
    public ArrayList<AppUnit> getMockedUnits() {
        val mockedUnits = new ArrayList<AppUnit>();
        val mockedVehicles = VehicleMock.getMockedVehicles();
        val mockedFirefighters = FirefighterMock.getMockedFirefighters();

        val unit1 = new AppUnit(
                1, "OSP Ceradz Dolny", "Ceradz Dolny, Powstancow Wielkopolskich 8, 64-553", null, null,
                mockedFirefighters.subList(0, 10).stream().map(Firefighter.class::cast).toList(),
                List.of(mockedVehicles.get(0), mockedVehicles.get(1)), new ArrayList<>()
        );
        mockedUnits.add(unit1);

        val unit2 = new AppUnit(
                2, "OSP Duszniki", "Duszniki, Swietego Floriana 5, 64-550", null, null,
                mockedFirefighters.subList(10, 20).stream().map(Firefighter.class::cast).toList(),
                List.of(mockedVehicles.get(2), mockedVehicles.get(3), mockedVehicles.get(4)), new ArrayList<>()
        );
        mockedUnits.add(unit2);

        val unit3 = new AppUnit(
                3, "OSP Bytyn", "Bytyn, Lipowa 7, 64-542", null, null,
                mockedFirefighters.subList(20, 30).stream().map(Firefighter.class::cast).toList(),
                List.of(mockedVehicles.get(5), mockedVehicles.get(6)), new ArrayList<>()
        );
        mockedUnits.add(unit3);

        val unit4 = new AppUnit(
                4, "OSP Podrzewie", "Podrzewie, Dluga 41, 64-541", null, null,
                mockedFirefighters.subList(30, 40).stream().map(Firefighter.class::cast).toList(),
                List.of(mockedVehicles.get(7), mockedVehicles.get(8)), new ArrayList<>()
        );
        mockedUnits.add(unit4);
        
        return mockedUnits;
    }

    public ArrayList<AppUnit> getMockedUnitsWithIncidents() {
        val mockedUnits = getMockedUnits();
        val mockedIncidents = getMockedIncidents();

        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(0).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(0).getDeployments().get(1));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(1).getDeployments().get(0));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(2).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(2).getDeployments().get(1));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(3).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(3).getDeployments().get(1));
        mockedUnits.get(3).getIncidentHistory().add(mockedIncidents.get(3).getDeployments().get(2));
        mockedUnits.get(2).getIncidentHistory().add(mockedIncidents.get(3).getDeployments().get(3));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(4).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(4).getDeployments().get(1));
        mockedUnits.get(3).getIncidentHistory().add(mockedIncidents.get(4).getDeployments().get(2));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(5).getDeployments().get(0));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(6).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(6).getDeployments().get(1));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(7).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(7).getDeployments().get(1));
        mockedUnits.get(3).getIncidentHistory().add(mockedIncidents.get(7).getDeployments().get(2));
        mockedUnits.get(2).getIncidentHistory().add(mockedIncidents.get(7).getDeployments().get(3));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(8).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(8).getDeployments().get(1));
        mockedUnits.get(3).getIncidentHistory().add(mockedIncidents.get(8).getDeployments().get(2));
        mockedUnits.get(2).getIncidentHistory().add(mockedIncidents.get(8).getDeployments().get(3));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(9).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(9).getDeployments().get(1));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(10).getDeployments().get(0));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(11).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(11).getDeployments().get(1));
        mockedUnits.get(3).getIncidentHistory().add(mockedIncidents.get(11).getDeployments().get(2));
        mockedUnits.get(2).getIncidentHistory().add(mockedIncidents.get(11).getDeployments().get(3));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(12).getDeployments().get(0));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(13).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(13).getDeployments().get(1));
        mockedUnits.get(3).getIncidentHistory().add(mockedIncidents.get(13).getDeployments().get(2));
        mockedUnits.get(0).getIncidentHistory().add(mockedIncidents.get(14).getDeployments().get(0));
        mockedUnits.get(1).getIncidentHistory().add(mockedIncidents.get(14).getDeployments().get(1));

        return mockedUnits;
    }
}