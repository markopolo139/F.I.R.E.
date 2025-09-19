package mskswwmz.f_i_r_e.app.mocks;

import mskswwmz.f_i_r_e.app.persistence.entities.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class IncidentMock {
    public static ArrayList<Incident> getMockedIncidents() {
        ArrayList<Incident> incidents = new ArrayList<>();
        ArrayList<ProcessedReport> processedReports = ProcessedReportMock.getMockedProcessedReports();
        ArrayList<Unit> units = UnitMock.getMockedUnits();
        ArrayList<Vehicle> vehicles = VehicleMock.getMockedVehicles();
        ArrayList<Firefighter> firefighters = FirefighterMock.getMockedFirefighters();

        Incident incident1 = new Incident(1, false, processedReports.get(0), new HashSet<>());
        IncidentDeployment incident1Deployment1 = new IncidentDeployment(1,
                null,
                units.get(0),
                LocalDateTime.of(2025, 1, 1, 17, 45),
                new HashSet<>());
        IncidentDeploymentVehicle incident1Deployment1Vehicle1 = new IncidentDeploymentVehicle(1,
                null,
                vehicles.get(0),
                LocalDateTime.of(2025, 1, 1, 17, 49),
                LocalDateTime.of(2025, 1, 1, 17, 52),
                Stream.of(0, 2, 4, 5, 7, 8).map(firefighters::get).collect(Collectors.toSet()));
        incident1Deployment1.addDeployedVehicle(incident1Deployment1Vehicle1);
        incident1.addDeployment(incident1Deployment1);

        IncidentDeployment incident1Deployment2 = new IncidentDeployment(2,
                null,
                units.get(1),
                LocalDateTime.of(2025, 1, 1, 17, 45),
                new HashSet<>());
        IncidentDeploymentVehicle incident1Deployment2Vehicle1 = new IncidentDeploymentVehicle(2,
                null,
                vehicles.get(4),
                LocalDateTime.of(2025, 1, 1, 17, 48),
                LocalDateTime.of(2025, 1, 1, 18, 2),
                Stream.of(10, 11, 12, 14, 15).map(firefighters::get).collect(Collectors.toSet()));
        incident1Deployment2.addDeployedVehicle(incident1Deployment2Vehicle1);
        incident1.addDeployment(incident1Deployment2);


        Incident incident2 = new Incident(2, false, processedReports.get(1), new HashSet<>());
        IncidentDeployment incident2Deployment1 = new IncidentDeployment(3,
                null,
                units.get(0),
                LocalDateTime.of(2025, 1, 5, 16, 59),
                new HashSet<>());
        IncidentDeploymentVehicle incident2Deployment1Vehicle1 = new IncidentDeploymentVehicle(3,
                null,
                vehicles.get(1),
                LocalDateTime.of(2025, 1, 5, 17, 5),
                LocalDateTime.of(2025, 1, 5, 17, 37),
                Stream.of(1, 2, 4, 6, 7, 8).map(firefighters::get).collect(Collectors.toSet()));
        incident2Deployment1.addDeployedVehicle(incident2Deployment1Vehicle1);
        incident2.addDeployment(incident2Deployment1);

        Incident incident3 = new Incident(3, false, processedReports.get(2), new HashSet<>());
        IncidentDeployment incident3Deployment1 = new IncidentDeployment(4,
                null,
                units.get(0),
                LocalDateTime.of(2025, 2, 10, 6, 17),
                new HashSet<>());
        IncidentDeploymentVehicle incident3Deployment1Vehicle1 = new IncidentDeploymentVehicle(4,
                null,
                vehicles.get(0),
                LocalDateTime.of(2025, 2, 10, 6, 23),
                LocalDateTime.of(2025, 2, 10, 8, 4),
                Stream.of(0, 1, 2, 5, 7, 9).map(firefighters::get).collect(Collectors.toSet()));
        incident3Deployment1.addDeployedVehicle(incident3Deployment1Vehicle1);
        incident3.addDeployment(incident3Deployment1);

        IncidentDeployment incident3Deployment2 = new IncidentDeployment(5,
                null,
                units.get(1),
                LocalDateTime.of(2025, 2, 10, 6, 17),
                new HashSet<>());
        IncidentDeploymentVehicle incident3Deployment2Vehicle1 = new IncidentDeploymentVehicle(5,
                null,
                vehicles.get(4),
                LocalDateTime.of(2025, 2, 10, 6, 21),
                LocalDateTime.of(2025, 2, 10, 8, 8),
                Stream.of(10, 11, 12, 13, 18, 19).map(firefighters::get).collect(Collectors.toSet()));
        incident3Deployment2.addDeployedVehicle(incident3Deployment2Vehicle1);
        incident3.addDeployment(incident3Deployment2);


        Incident incident4 = new Incident(4, false, processedReports.get(3), new HashSet<>());
        Incident incident5 = new Incident(5, false, processedReports.get(4), new HashSet<>());
        Incident incident6 = new Incident(6, false, processedReports.get(5), new HashSet<>());
        Incident incident7 = new Incident(7, false, processedReports.get(6), new HashSet<>());
        Incident incident8 = new Incident(8, false, processedReports.get(7), new HashSet<>());
        Incident incident9 = new Incident(9, false, processedReports.get(8), new HashSet<>());
        Incident incident10 = new Incident(10, false, processedReports.get(9), new HashSet<>());
        Incident incident11 = new Incident(11, false, processedReports.get(10), new HashSet<>());
        Incident incident12 = new Incident(12, false, processedReports.get(11), new HashSet<>());
        Incident incident13 = new Incident(13, false, processedReports.get(12), new HashSet<>());
        Incident incident14 = new Incident(14, false, processedReports.get(13), new HashSet<>());
        Incident incident15 = new Incident(15, false, processedReports.get(14), new HashSet<>());

        incidents.add(incident1);
        incidents.add(incident2);
        incidents.add(incident3);
        incidents.add(incident4);
        incidents.add(incident5);
        incidents.add(incident6);
        incidents.add(incident7);
        incidents.add(incident8);
        incidents.add(incident9);
        incidents.add(incident10);
        incidents.add(incident11);
        incidents.add(incident12);
        incidents.add(incident13);
        incidents.add(incident14);
        incidents.add(incident15);

        return incidents;
    }
}