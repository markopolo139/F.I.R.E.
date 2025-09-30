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
        IncidentDeployment incident4Deployment1 = new IncidentDeployment(6,
                null,
                units.get(0),
                LocalDateTime.of(2025, 5, 5, 12, 30),
                new HashSet<>());
        IncidentDeploymentVehicle incident4Deployment1Vehicle1 = new IncidentDeploymentVehicle(6,
                null,
                vehicles.get(0),
                LocalDateTime.of(2025, 5, 5, 12, 34),
                LocalDateTime.of(2025, 5, 5, 15, 29),
                Stream.of(0, 2, 4, 5, 7, 9).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident4Deployment1Vehicle2 = new IncidentDeploymentVehicle(7,
                null,
                vehicles.get(1),
                LocalDateTime.of(2025, 5, 5, 12, 36),
                LocalDateTime.of(2025, 5, 5, 15, 29),
                Stream.of(1, 3, 6, 8).map(firefighters::get).collect(Collectors.toSet()));
        incident4Deployment1.addDeployedVehicle(incident4Deployment1Vehicle1);
        incident4Deployment1.addDeployedVehicle(incident4Deployment1Vehicle2);
        incident4.addDeployment(incident4Deployment1);

        IncidentDeployment incident4Deployment2 = new IncidentDeployment(7,
                null,
                units.get(1),
                LocalDateTime.of(2025, 5, 5, 12, 30),
                new HashSet<>());
        IncidentDeploymentVehicle incident4Deployment2Vehicle1 = new IncidentDeploymentVehicle(8,
                null,
                vehicles.get(2),
                LocalDateTime.of(2025, 5, 5, 12, 33),
                LocalDateTime.of(2025, 5, 5, 15, 35),
                Stream.of(10, 12, 14, 15, 17).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident4Deployment2Vehicle2 = new IncidentDeploymentVehicle(9,
                null,
                vehicles.get(3),
                LocalDateTime.of(2025, 5, 5, 12, 35),
                LocalDateTime.of(2025, 5, 5, 15, 35),
                Stream.of(11, 13, 16, 18, 19).map(firefighters::get).collect(Collectors.toSet()));
        incident4Deployment2.addDeployedVehicle(incident4Deployment2Vehicle1);
        incident4Deployment2.addDeployedVehicle(incident4Deployment2Vehicle2);
        incident4.addDeployment(incident4Deployment2);

        IncidentDeployment incident4Deployment3 = new IncidentDeployment(8,
                null,
                units.get(3),
                LocalDateTime.of(2025, 5, 5, 12, 31),
                new HashSet<>());
        IncidentDeploymentVehicle incident4Deployment3Vehicle1 = new IncidentDeploymentVehicle(10,
                null,
                vehicles.get(7),
                LocalDateTime.of(2025, 5, 5, 12, 36),
                LocalDateTime.of(2025, 5, 5, 15, 33),
                Stream.of(30, 31, 32, 33, 36).map(firefighters::get).collect(Collectors.toSet()));
        incident4Deployment3.addDeployedVehicle(incident4Deployment3Vehicle1);
        incident4.addDeployment(incident4Deployment3);

        IncidentDeployment incident4Deployment4 = new IncidentDeployment(9,
                null,
                units.get(2),
                LocalDateTime.of(2025, 5, 5, 12, 45),
                new HashSet<>());
        IncidentDeploymentVehicle incident4Deployment4Vehicle1 = new IncidentDeploymentVehicle(11,
                null,
                vehicles.get(5),
                LocalDateTime.of(2025, 5, 5, 12, 47),
                LocalDateTime.of(2025, 5, 5, 15, 31),
                Stream.of(21, 22, 24, 25, 28, 29).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident4Deployment4Vehicle2 = new IncidentDeploymentVehicle(12,
                null,
                vehicles.get(6),
                LocalDateTime.of(2025, 5, 5, 12, 53),
                LocalDateTime.of(2025, 5, 5, 15, 31),
                Stream.of(23, 26, 27).map(firefighters::get).collect(Collectors.toSet()));
        incident4Deployment4.addDeployedVehicle(incident4Deployment4Vehicle1);
        incident4Deployment4.addDeployedVehicle(incident4Deployment4Vehicle2);
        incident4.addDeployment(incident4Deployment4);


        Incident incident5 = new Incident(5, false, processedReports.get(4), new HashSet<>());
        IncidentDeployment incident5Deployment1 = new IncidentDeployment(10,
                null,
                units.get(0),
                LocalDateTime.of(2025, 6, 26, 22, 2),
                new HashSet<>());
        IncidentDeploymentVehicle incident5Deployment1Vehicle1 = new IncidentDeploymentVehicle(13,
                null,
                vehicles.get(1),
                LocalDateTime.of(2025, 6, 26, 22, 6),
                LocalDateTime.of(2025, 6, 6, 0, 38),
                Stream.of(0, 2, 4, 5, 8, 9).map(firefighters::get).collect(Collectors.toSet()));
        incident5Deployment1.addDeployedVehicle(incident5Deployment1Vehicle1);
        incident5.addDeployment(incident5Deployment1);

        IncidentDeployment incident5Deployment2 = new IncidentDeployment(11,
                null,
                units.get(1),
                LocalDateTime.of(2025, 6, 26, 22, 2),
                new HashSet<>());
        IncidentDeploymentVehicle incident5Deployment2Vehicle1 = new IncidentDeploymentVehicle(14,
                null,
                vehicles.get(2),
                LocalDateTime.of(2025, 6, 26, 22, 6),
                LocalDateTime.of(2025, 6, 6, 0, 18),
                Stream.of(10, 12, 14, 15, 17, 19).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident5Deployment2Vehicle2 = new IncidentDeploymentVehicle(15,
                null,
                vehicles.get(3),
                LocalDateTime.of(2025, 6, 26, 22, 6),
                LocalDateTime.of(2025, 6, 6, 5, 33),
                Stream.of(11, 13, 16, 18).map(firefighters::get).collect(Collectors.toSet()));
        incident5Deployment2.addDeployedVehicle(incident5Deployment2Vehicle1);
        incident5Deployment2.addDeployedVehicle(incident5Deployment2Vehicle2);
        incident5.addDeployment(incident5Deployment2);

        IncidentDeployment incident5Deployment3 = new IncidentDeployment(12,
                null,
                units.get(3),
                LocalDateTime.of(2025, 6, 26, 22, 2),
                new HashSet<>());
        IncidentDeploymentVehicle incident5Deployment3Vehicle1 = new IncidentDeploymentVehicle(16,
                null,
                vehicles.get(7),
                LocalDateTime.of(2025, 6, 26, 22, 6),
                LocalDateTime.of(2025, 6, 6, 0, 25),
                Stream.of(30, 31, 32, 34, 36, 38).map(firefighters::get).collect(Collectors.toSet()));
        incident5Deployment3.addDeployedVehicle(incident5Deployment3Vehicle1);
        incident5.addDeployment(incident5Deployment3);


        Incident incident6 = new Incident(6, false, processedReports.get(5), new HashSet<>());
        IncidentDeployment incident6Deployment1 = new IncidentDeployment(13,
                null,
                units.get(0),
                LocalDateTime.of(2024, 1, 2, 16, 27),
                new HashSet<>());
        IncidentDeploymentVehicle incident6Deployment1Vehicle1 = new IncidentDeploymentVehicle(17,
                null,
                vehicles.get(0),
                LocalDateTime.of(2024, 1, 2, 16, 32),
                LocalDateTime.of(2024, 1, 2, 17, 40),
                Stream.of(0, 1, 3, 5, 7, 9).map(firefighters::get).collect(Collectors.toSet()));
        incident6Deployment1.addDeployedVehicle(incident6Deployment1Vehicle1);
        incident6.addDeployment(incident6Deployment1);


        Incident incident7 = new Incident(7, false, processedReports.get(6), new HashSet<>());
        IncidentDeployment incident7Deployment1 = new IncidentDeployment(14,
                null,
                units.get(0),
                LocalDateTime.of(2024, 1, 16, 16, 1),
                new HashSet<>());
        IncidentDeploymentVehicle incident7Deployment1Vehicle1 = new IncidentDeploymentVehicle(18,
                null,
                vehicles.get(1),
                LocalDateTime.of(2024, 1, 2, 16, 6),
                LocalDateTime.of(2024, 1, 2, 17, 25),
                Stream.of(0, 2, 3, 5, 7, 8).map(firefighters::get).collect(Collectors.toSet()));
        incident7Deployment1.addDeployedVehicle(incident7Deployment1Vehicle1);
        incident7.addDeployment(incident7Deployment1);

        IncidentDeployment incident7Deployment2 = new IncidentDeployment(15,
                null,
                units.get(1),
                LocalDateTime.of(2024, 1, 16, 16, 1),
                new HashSet<>());
        IncidentDeploymentVehicle incident7Deployment2Vehicle1 = new IncidentDeploymentVehicle(19,
                null,
                vehicles.get(2),
                LocalDateTime.of(2024, 1, 2, 16, 5),
                LocalDateTime.of(2024, 1, 2, 17, 40),
                Stream.of(10, 12, 13, 15, 17, 19).map(firefighters::get).collect(Collectors.toSet()));
        incident7Deployment2.addDeployedVehicle(incident7Deployment2Vehicle1);
        incident7.addDeployment(incident7Deployment2);


        Incident incident8 = new Incident(8, false, processedReports.get(7), new HashSet<>());
        IncidentDeployment incident8Deployment1 = new IncidentDeployment(16,
                null,
                units.get(0),
                LocalDateTime.of(2024, 3, 1, 21, 23),
                new HashSet<>());
        IncidentDeploymentVehicle incident8Deployment1Vehicle1 = new IncidentDeploymentVehicle(20,
                null,
                vehicles.get(1),
                LocalDateTime.of(2024, 3, 1, 21, 29),
                LocalDateTime.of(2024, 3, 1, 22, 29),
                Stream.of(0, 1, 4, 6, 8, 9).map(firefighters::get).collect(Collectors.toSet()));
        incident8Deployment1.addDeployedVehicle(incident8Deployment1Vehicle1);
        incident8.addDeployment(incident8Deployment1);

        IncidentDeployment incident8Deployment2 = new IncidentDeployment(17,
                null,
                units.get(1),
                LocalDateTime.of(2024, 3, 1, 21, 23),
                new HashSet<>());
        IncidentDeploymentVehicle incident8Deployment2Vehicle1 = new IncidentDeploymentVehicle(21,
                null,
                vehicles.get(2),
                LocalDateTime.of(2024, 3, 1, 21, 25),
                LocalDateTime.of(2024, 3, 1, 22, 30),
                Stream.of(10, 11, 13, 15, 17, 18).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident8Deployment2Vehicle2 = new IncidentDeploymentVehicle(22,
                null,
                vehicles.get(3),
                LocalDateTime.of(2024, 3, 1, 21, 28),
                LocalDateTime.of(2024, 3, 1, 22, 30),
                Stream.of(12, 14, 16, 19).map(firefighters::get).collect(Collectors.toSet()));
        incident8Deployment2.addDeployedVehicle(incident8Deployment2Vehicle1);
        incident8Deployment2.addDeployedVehicle(incident8Deployment2Vehicle2);
        incident8.addDeployment(incident8Deployment2);

        IncidentDeployment incident8Deployment3 = new IncidentDeployment(18,
                null,
                units.get(3),
                LocalDateTime.of(2024, 3, 1, 21, 20),
                new HashSet<>());
        IncidentDeploymentVehicle incident8Deployment3Vehicle1 = new IncidentDeploymentVehicle(23,
                null,
                vehicles.get(7),
                LocalDateTime.of(2024, 3, 1, 21, 23),
                LocalDateTime.of(2024, 3, 1, 22, 59),
                Stream.of(30, 31, 32, 34, 36, 37).map(firefighters::get).collect(Collectors.toSet()));
        incident8Deployment3.addDeployedVehicle(incident8Deployment3Vehicle1);
        incident8.addDeployment(incident8Deployment3);

        IncidentDeployment incident8Deployment4 = new IncidentDeployment(19,
                null,
                units.get(2),
                LocalDateTime.of(2024, 3, 1, 21, 20),
                new HashSet<>());
        IncidentDeploymentVehicle incident8Deployment4Vehicle1 = new IncidentDeploymentVehicle(24,
                null,
                vehicles.get(5),
                LocalDateTime.of(2024, 3, 1, 21, 24),
                LocalDateTime.of(2024, 3, 1, 22, 55),
                Stream.of(21, 22, 23, 25, 28).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident8Deployment4Vehicle2 = new IncidentDeploymentVehicle(25,
                null,
                vehicles.get(6),
                LocalDateTime.of(2024, 3, 1, 21, 25),
                LocalDateTime.of(2024, 3, 1, 22, 55),
                Stream.of(20, 24, 26, 27).map(firefighters::get).collect(Collectors.toSet()));
        incident8Deployment4.addDeployedVehicle(incident8Deployment4Vehicle1);
        incident8Deployment4.addDeployedVehicle(incident8Deployment4Vehicle2);
        incident8.addDeployment(incident8Deployment4);


        Incident incident9 = new Incident(9, false, processedReports.get(8), new HashSet<>());
        IncidentDeployment incident9Deployment1 = new IncidentDeployment(20,
                null,
                units.get(0),
                LocalDateTime.of(2024, 3, 17, 16, 42),
                new HashSet<>());
        IncidentDeploymentVehicle incident9Deployment1Vehicle1 = new IncidentDeploymentVehicle(26,
                null,
                vehicles.get(1),
                LocalDateTime.of(2024, 3, 17, 16, 45),
                LocalDateTime.of(2024, 3, 17, 19, 5),
                Stream.of(0, 4, 6, 8, 9).map(firefighters::get).collect(Collectors.toSet()));
        incident9Deployment1.addDeployedVehicle(incident9Deployment1Vehicle1);
        incident9.addDeployment(incident9Deployment1);

        IncidentDeployment incident9Deployment2 = new IncidentDeployment(21,
                null,
                units.get(1),
                LocalDateTime.of(2024, 3, 17, 16, 42),
                new HashSet<>());
        IncidentDeploymentVehicle incident9Deployment2Vehicle1 = new IncidentDeploymentVehicle(27,
                null,
                vehicles.get(2),
                LocalDateTime.of(2024, 3, 17, 16, 45),
                LocalDateTime.of(2024, 3, 17, 19, 15),
                Stream.of(10, 11, 15, 17, 18).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident9Deployment2Vehicle2 = new IncidentDeploymentVehicle(28,
                null,
                vehicles.get(3),
                LocalDateTime.of(2024, 3, 17, 16, 47),
                LocalDateTime.of(2024, 3, 17, 19, 15),
                Stream.of(12, 14, 16, 19).map(firefighters::get).collect(Collectors.toSet()));
        incident9Deployment2.addDeployedVehicle(incident9Deployment2Vehicle1);
        incident9Deployment2.addDeployedVehicle(incident9Deployment2Vehicle2);
        incident9.addDeployment(incident9Deployment2);

        IncidentDeployment incident9Deployment3 = new IncidentDeployment(22,
                null,
                units.get(3),
                LocalDateTime.of(2024, 3, 17, 16, 42),
                new HashSet<>());
        IncidentDeploymentVehicle incident9Deployment3Vehicle1 = new IncidentDeploymentVehicle(29,
                null,
                vehicles.get(7),
                LocalDateTime.of(2024, 3, 17, 16, 46),
                LocalDateTime.of(2024, 3, 17, 19, 17),
                Stream.of(31, 32, 34, 36, 37, 39).map(firefighters::get).collect(Collectors.toSet()));
        incident9Deployment3.addDeployedVehicle(incident9Deployment3Vehicle1);
        incident9.addDeployment(incident9Deployment3);

        IncidentDeployment incident9Deployment4 = new IncidentDeployment(23,
                null,
                units.get(2),
                LocalDateTime.of(2024, 3, 17, 16, 43),
                new HashSet<>());
        IncidentDeploymentVehicle incident9Deployment4Vehicle1 = new IncidentDeploymentVehicle(30,
                null,
                vehicles.get(5),
                LocalDateTime.of(2024, 3, 17, 16, 48),
                LocalDateTime.of(2024, 3, 17, 19, 15),
                Stream.of(20, 21, 22, 23, 27, 28).map(firefighters::get).collect(Collectors.toSet()));
        incident9Deployment4.addDeployedVehicle(incident9Deployment4Vehicle1);
        incident9.addDeployment(incident9Deployment4);


        Incident incident10 = new Incident(10, false, processedReports.get(9), new HashSet<>());
        IncidentDeployment incident10Deployment1 = new IncidentDeployment(24,
                null,
                units.get(0),
                LocalDateTime.of(2024, 6, 25, 19, 0),
                new HashSet<>());
        IncidentDeploymentVehicle incident10Deployment1Vehicle1 = new IncidentDeploymentVehicle(31,
                null,
                vehicles.get(0),
                LocalDateTime.of(2024, 6, 25, 19, 5),
                LocalDateTime.of(2024, 6, 25, 19, 46),
                Stream.of(0, 1, 2, 6, 7).map(firefighters::get).collect(Collectors.toSet()));
        incident10Deployment1.addDeployedVehicle(incident10Deployment1Vehicle1);
        incident10.addDeployment(incident10Deployment1);

        IncidentDeployment incident10Deployment2 = new IncidentDeployment(25,
                null,
                units.get(1),
                LocalDateTime.of(2024, 6, 25, 19, 0),
                new HashSet<>());
        IncidentDeploymentVehicle incident10Deployment2Vehicle1 = new IncidentDeploymentVehicle(32,
                null,
                vehicles.get(4),
                LocalDateTime.of(2024, 6, 25, 19, 4),
                LocalDateTime.of(2024, 6, 25, 19, 59),
                Stream.of(10, 11, 12, 13, 18).map(firefighters::get).collect(Collectors.toSet()));
        incident10Deployment2.addDeployedVehicle(incident10Deployment2Vehicle1);
        incident10.addDeployment(incident10Deployment2);


        Incident incident11 = new Incident(11, false, processedReports.get(10), new HashSet<>());
        IncidentDeployment incident11Deployment1 = new IncidentDeployment(26,
                null,
                units.get(0),
                LocalDateTime.of(2024, 7, 11, 9, 47),
                new HashSet<>());
        IncidentDeploymentVehicle incident11Deployment1Vehicle1 = new IncidentDeploymentVehicle(33,
                null,
                vehicles.get(0),
                LocalDateTime.of(2024, 7, 11, 9, 55),
                LocalDateTime.of(2024, 7, 11, 10, 29),
                Stream.of(0, 1, 3, 4, 5, 9).map(firefighters::get).collect(Collectors.toSet()));
        incident11Deployment1.addDeployedVehicle(incident11Deployment1Vehicle1);
        incident11.addDeployment(incident11Deployment1);


        Incident incident12 = new Incident(12, false, processedReports.get(11), new HashSet<>());
        IncidentDeployment incident12Deployment1 = new IncidentDeployment(27,
                null,
                units.get(0),
                LocalDateTime.of(2024, 11, 14, 11, 55),
                new HashSet<>());
        IncidentDeploymentVehicle incident12Deployment1Vehicle1 = new IncidentDeploymentVehicle(34,
                null,
                vehicles.get(1),
                LocalDateTime.of(2024, 11, 14, 12, 4),
                LocalDateTime.of(2024, 11, 14, 16, 1),
                Stream.of(0, 1, 4, 6, 8, 9).map(firefighters::get).collect(Collectors.toSet()));
        incident12Deployment1.addDeployedVehicle(incident12Deployment1Vehicle1);
        incident12.addDeployment(incident12Deployment1);

        IncidentDeployment incident12Deployment2 = new IncidentDeployment(28,
                null,
                units.get(1),
                LocalDateTime.of(2024, 11, 14, 11, 55),
                new HashSet<>());
        IncidentDeploymentVehicle incident12Deployment2Vehicle1 = new IncidentDeploymentVehicle(35,
                null,
                vehicles.get(2),
                LocalDateTime.of(2024, 11, 14, 11, 58),
                LocalDateTime.of(2024, 11, 14, 16, 10),
                Stream.of(10, 11, 15, 17, 18).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident12Deployment2Vehicle2 = new IncidentDeploymentVehicle(36,
                null,
                vehicles.get(3),
                LocalDateTime.of(2024, 11, 14, 12, 2),
                LocalDateTime.of(2024, 11, 14, 16, 10),
                Stream.of(12, 13, 14, 16, 19).map(firefighters::get).collect(Collectors.toSet()));
        incident12Deployment2.addDeployedVehicle(incident12Deployment2Vehicle1);
        incident12Deployment2.addDeployedVehicle(incident12Deployment2Vehicle2);
        incident12.addDeployment(incident12Deployment2);

        IncidentDeployment incident12Deployment3 = new IncidentDeployment(29,
                null,
                units.get(3),
                LocalDateTime.of(2024, 11, 14, 11, 55),
                new HashSet<>());
        IncidentDeploymentVehicle incident12Deployment3Vehicle1 = new IncidentDeploymentVehicle(37,
                null,
                vehicles.get(7),
                LocalDateTime.of(2024, 11, 14, 11, 59),
                LocalDateTime.of(2024, 11, 14, 16, 15),
                Stream.of(31, 33, 34, 36, 37).map(firefighters::get).collect(Collectors.toSet()));
        incident12Deployment3.addDeployedVehicle(incident12Deployment3Vehicle1);
        incident12.addDeployment(incident12Deployment3);

        IncidentDeployment incident12Deployment4 = new IncidentDeployment(30,
                null,
                units.get(2),
                LocalDateTime.of(2024, 11, 14, 11, 59),
                new HashSet<>());
        IncidentDeploymentVehicle incident12Deployment4Vehicle1 = new IncidentDeploymentVehicle(38,
                null,
                vehicles.get(5),
                LocalDateTime.of(2024, 11, 14, 12, 7),
                LocalDateTime.of(2024, 11, 14, 16, 23),
                Stream.of(20, 21, 22, 23).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident12Deployment4Vehicle2 = new IncidentDeploymentVehicle(39,
                null,
                vehicles.get(6),
                LocalDateTime.of(2024, 11, 14, 12, 10),
                LocalDateTime.of(2024, 11, 14, 16, 23),
                Stream.of(24, 25, 26, 27, 29).map(firefighters::get).collect(Collectors.toSet()));
        incident12Deployment4.addDeployedVehicle(incident12Deployment4Vehicle1);
        incident12Deployment4.addDeployedVehicle(incident12Deployment4Vehicle2);
        incident12.addDeployment(incident12Deployment4);


        Incident incident13 = new Incident(13, false, processedReports.get(12), new HashSet<>());
        IncidentDeployment incident13Deployment1 = new IncidentDeployment(31,
                null,
                units.get(0),
                LocalDateTime.of(2024, 12, 15, 0, 25),
                new HashSet<>());
        IncidentDeploymentVehicle incident13Deployment1Vehicle1 = new IncidentDeploymentVehicle(40,
                null,
                vehicles.get(1),
                LocalDateTime.of(2024, 12, 15, 0, 31),
                LocalDateTime.of(2024, 12, 15, 1, 15),
                Stream.of(0, 1, 4, 6, 9).map(firefighters::get).collect(Collectors.toSet()));
        incident13Deployment1.addDeployedVehicle(incident13Deployment1Vehicle1);
        incident13.addDeployment(incident13Deployment1);


        Incident incident14 = new Incident(14, false, processedReports.get(13), new HashSet<>());
        IncidentDeployment incident14Deployment1 = new IncidentDeployment(32,
                null,
                units.get(0),
                LocalDateTime.of(2024, 12, 18, 20, 52),
                new HashSet<>());
        IncidentDeploymentVehicle incident14Deployment1Vehicle1 = new IncidentDeploymentVehicle(41,
                null,
                vehicles.get(1),
                LocalDateTime.of(2024, 12, 18, 20, 54),
                LocalDateTime.of(2024, 12, 18, 23, 9),
                Stream.of(0, 3, 4, 5, 7).map(firefighters::get).collect(Collectors.toSet()));
        incident14Deployment1.addDeployedVehicle(incident14Deployment1Vehicle1);
        incident14.addDeployment(incident14Deployment1);

        IncidentDeployment incident14Deployment2 = new IncidentDeployment(33,
                null,
                units.get(1),
                LocalDateTime.of(2024, 12, 18, 20, 52),
                new HashSet<>());
        IncidentDeploymentVehicle incident14Deployment2Vehicle1 = new IncidentDeploymentVehicle(42,
                null,
                vehicles.get(2),
                LocalDateTime.of(2024, 12, 18, 20, 55),
                LocalDateTime.of(2024, 12, 18, 23, 49),
                Stream.of(10, 11, 15, 17, 18).map(firefighters::get).collect(Collectors.toSet()));
        IncidentDeploymentVehicle incident14Deployment2Vehicle2 = new IncidentDeploymentVehicle(43,
                null,
                vehicles.get(3),
                LocalDateTime.of(2024, 12, 18, 20, 58),
                LocalDateTime.of(2024, 12, 18, 23, 49),
                Stream.of(12, 14, 16, 19).map(firefighters::get).collect(Collectors.toSet()));
        incident14Deployment2.addDeployedVehicle(incident14Deployment2Vehicle1);
        incident14Deployment2.addDeployedVehicle(incident14Deployment2Vehicle2);
        incident14.addDeployment(incident14Deployment2);

        IncidentDeployment incident14Deployment3 = new IncidentDeployment(34,
                null,
                units.get(3),
                LocalDateTime.of(2024, 12, 18, 20, 52),
                new HashSet<>());
        IncidentDeploymentVehicle incident14Deployment3Vehicle1 = new IncidentDeploymentVehicle(44,
                null,
                vehicles.get(7),
                LocalDateTime.of(2024, 12, 18, 20, 56),
                LocalDateTime.of(2024, 12, 18, 23, 2),
                Stream.of(32, 33, 34, 36, 38, 39).map(firefighters::get).collect(Collectors.toSet()));
        incident14Deployment3.addDeployedVehicle(incident14Deployment3Vehicle1);
        incident14.addDeployment(incident14Deployment3);


        Incident incident15 = new Incident(15, false, processedReports.get(14), new HashSet<>());
        IncidentDeployment incident15Deployment1 = new IncidentDeployment(35,
                null,
                units.get(0),
                LocalDateTime.of(2024, 12, 22, 9, 55),
                new HashSet<>());
        IncidentDeploymentVehicle incident15Deployment1Vehicle1 = new IncidentDeploymentVehicle(45,
                null,
                vehicles.get(1),
                LocalDateTime.of(2024, 12, 22, 10, 1),
                LocalDateTime.of(2024, 12, 22, 11, 12),
                Stream.of(0, 1, 3, 4, 5, 6).map(firefighters::get).collect(Collectors.toSet()));
        incident15Deployment1.addDeployedVehicle(incident15Deployment1Vehicle1);
        incident15.addDeployment(incident15Deployment1);

        IncidentDeployment incident15Deployment2 = new IncidentDeployment(36,
                null,
                units.get(1),
                LocalDateTime.of(2024, 12, 22, 9, 55),
                new HashSet<>());
        IncidentDeploymentVehicle incident15Deployment2Vehicle1 = new IncidentDeploymentVehicle(46,
                null,
                vehicles.get(2),
                LocalDateTime.of(2024, 12, 22, 9, 59),
                LocalDateTime.of(2024, 12, 22, 11, 17),
                Stream.of(10, 11, 12, 17, 19).map(firefighters::get).collect(Collectors.toSet()));
        incident15Deployment2.addDeployedVehicle(incident15Deployment2Vehicle1);
        incident15.addDeployment(incident15Deployment2);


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