package mskswwmz.f_i_r_e.app.services;

import lombok.experimental.UtilityClass;
import lombok.val;
import mskswwmz.f_i_r_e.app.entities.AppIncident;
import mskswwmz.f_i_r_e.app.entities.AppIncidentDeployment;
import mskswwmz.f_i_r_e.app.entities.AppIncidentDeploymentVehicle;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@UtilityClass
class IncidentMock {
    ArrayList<AppIncident> getMockedIncidents() {
        val incidents = new ArrayList<AppIncident>();
        val processedReports = ProcessedReportMock.getMockedProcessedReports();
        val vehicles = VehicleMock.getMockedVehicles();
        val units = UnitMock.getMockedUnits();
        val firefighters = FirefighterMock.getMockedFirefighters();

        val incident1Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(1,
                vehicles.getFirst(),
                LocalDateTime.of(2025, 1, 1, 17, 49),
                LocalDateTime.of(2025, 1, 1, 17, 52),
                Stream.of(0, 2, 4, 5, 7, 8).map(firefighters::get).collect(Collectors.toList())
        );
        val incident1Deployment1 = new AppIncidentDeployment(
                1, LocalDateTime.of(2025, 1, 1, 17, 45), List.of(incident1Deployment1Vehicle1)
        );
        val incident1Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(2,
                vehicles.get(4),
                LocalDateTime.of(2025, 1, 1, 17, 48),
                LocalDateTime.of(2025, 1, 1, 18, 2),
                Stream.of(10, 11, 12, 14, 15).map(firefighters::get).collect(Collectors.toList())
        );
        val incident1Deployment2 = new AppIncidentDeployment(
                2, LocalDateTime.of(2025, 1, 1, 17, 45), List.of(incident1Deployment2Vehicle1)
        );
        val incident1 = new AppIncident(1, false, processedReports.getFirst(), List.of(incident1Deployment1, incident1Deployment2));
        incident1.addDeployment(incident1Deployment1);
        units.getFirst().addDeployment(incident1Deployment1);
        incident1.addDeployment(incident1Deployment2);
        units.get(1).addDeployment(incident1Deployment2);

        val incident2Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(3,
                vehicles.get(1),
                LocalDateTime.of(2025, 1, 5, 17, 5),
                LocalDateTime.of(2025, 1, 5, 17, 37),
                Stream.of(1, 2, 4, 6, 7, 8).map(firefighters::get).collect(Collectors.toList())
        );
        val incident2Deployment1 = new AppIncidentDeployment(
                3, LocalDateTime.of(2025, 1, 5, 16, 59), List.of(incident2Deployment1Vehicle1)
        );
        val incident2 = new AppIncident(2, false, processedReports.get(1), List.of(incident2Deployment1));
        incident2.addDeployment(incident2Deployment1);
        units.getFirst().addDeployment(incident2Deployment1);

        val incident3Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(4,
                vehicles.get(0),
                LocalDateTime.of(2025, 2, 10, 6, 23),
                LocalDateTime.of(2025, 2, 10, 8, 4),
                Stream.of(0, 1, 2, 5, 7, 9).map(firefighters::get).collect(Collectors.toList())
        );
        val incident3Deployment1 = new AppIncidentDeployment(4,
                LocalDateTime.of(2025, 2, 10, 6, 17),
                List.of(incident3Deployment1Vehicle1)
        );
        val incident3Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(5,
                vehicles.get(4),
                LocalDateTime.of(2025, 2, 10, 6, 21),
                LocalDateTime.of(2025, 2, 10, 8, 8),
                Stream.of(10, 11, 12, 13, 18, 19).map(firefighters::get).collect(Collectors.toList())
        );
        val incident3Deployment2 = new AppIncidentDeployment(5,
                LocalDateTime.of(2025, 2, 10, 6, 17),
                List.of(incident3Deployment2Vehicle1)
        );
        val incident3 = new AppIncident(3, false, processedReports.get(2), List.of(incident3Deployment1, incident3Deployment2));
        incident3.addDeployment(incident3Deployment1);
        units.getFirst().addDeployment(incident3Deployment1);
        incident3.addDeployment(incident3Deployment2);
        units.get(1).addDeployment(incident3Deployment2);

        val incident4Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(6,
                vehicles.get(0),
                LocalDateTime.of(2025, 5, 5, 12, 34),
                LocalDateTime.of(2025, 5, 5, 15, 29),
                Stream.of(0, 2, 4, 5, 7, 9).map(firefighters::get).collect(Collectors.toList())
        );
        val incident4Deployment1Vehicle2 = new AppIncidentDeploymentVehicle(7,
                vehicles.get(1),
                LocalDateTime.of(2025, 5, 5, 12, 36),
                LocalDateTime.of(2025, 5, 5, 15, 29),
                Stream.of(1, 3, 6, 8).map(firefighters::get).collect(Collectors.toList())
        );
        val incident4Deployment1 = new AppIncidentDeployment(6,
                LocalDateTime.of(2025, 5, 5, 12, 30),
                List.of(incident4Deployment1Vehicle1, incident4Deployment1Vehicle2)
        );
        val incident4Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(8,
                vehicles.get(2),
                LocalDateTime.of(2025, 5, 5, 12, 33),
                LocalDateTime.of(2025, 5, 5, 15, 35),
                Stream.of(10, 12, 14, 15, 17).map(firefighters::get).collect(Collectors.toList())
        );
        val incident4Deployment2Vehicle2 = new AppIncidentDeploymentVehicle(9,
                vehicles.get(3),
                LocalDateTime.of(2025, 5, 5, 12, 35),
                LocalDateTime.of(2025, 5, 5, 15, 35),
                Stream.of(11, 13, 16, 18, 19).map(firefighters::get).collect(Collectors.toList())
        );
        val incident4Deployment2 = new AppIncidentDeployment(7,
                LocalDateTime.of(2025, 5, 5, 12, 30),
                List.of(incident4Deployment2Vehicle1, incident4Deployment2Vehicle2)
        );
        val incident4Deployment3Vehicle1 = new AppIncidentDeploymentVehicle(10,
                vehicles.get(7),
                LocalDateTime.of(2025, 5, 5, 12, 36),
                LocalDateTime.of(2025, 5, 5, 15, 33),
                Stream.of(30, 31, 32, 33, 36).map(firefighters::get).collect(Collectors.toList())
        );
        val incident4Deployment3 = new AppIncidentDeployment(8,
                LocalDateTime.of(2025, 5, 5, 12, 31),
                List.of(incident4Deployment3Vehicle1)
        );
        val incident4Deployment4Vehicle1 = new AppIncidentDeploymentVehicle(11,
                vehicles.get(5),
                LocalDateTime.of(2025, 5, 5, 12, 47),
                LocalDateTime.of(2025, 5, 5, 15, 31),
                Stream.of(21, 22, 24, 25, 28, 29).map(firefighters::get).collect(Collectors.toList())
        );
        val incident4Deployment4Vehicle2 = new AppIncidentDeploymentVehicle(12,
                vehicles.get(6),
                LocalDateTime.of(2025, 5, 5, 12, 53),
                LocalDateTime.of(2025, 5, 5, 15, 31),
                Stream.of(23, 26, 27).map(firefighters::get).collect(Collectors.toList())
        );
        val incident4Deployment4 = new AppIncidentDeployment(9,
                LocalDateTime.of(2025, 5, 5, 12, 45),
                List.of(incident4Deployment4Vehicle1, incident4Deployment4Vehicle2)
        );
        val incident4 = new AppIncident(4, false, processedReports.get(3), List.of(incident4Deployment1, incident4Deployment2, incident4Deployment3, incident4Deployment4));
        incident4.addDeployment(incident4Deployment1);
        units.getFirst().addDeployment(incident4Deployment1);
        incident4.addDeployment(incident4Deployment2);
        units.get(1).addDeployment(incident4Deployment2);
        incident4.addDeployment(incident4Deployment3);
        units.get(3).addDeployment(incident4Deployment3);
        incident4.addDeployment(incident4Deployment4);
        units.get(2).addDeployment(incident4Deployment4);

        val incident5Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(13,
                vehicles.get(1),
                LocalDateTime.of(2025, 6, 26, 22, 6),
                LocalDateTime.of(2025, 6, 6, 0, 38),
                Stream.of(0, 2, 4, 5, 8, 9).map(firefighters::get).collect(Collectors.toList())
        );
        val incident5Deployment1 = new AppIncidentDeployment(10,
                LocalDateTime.of(2025, 6, 26, 22, 2),
                List.of(incident5Deployment1Vehicle1)
        );
        val incident5Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(14,
                vehicles.get(2),
                LocalDateTime.of(2025, 6, 26, 22, 6),
                LocalDateTime.of(2025, 6, 6, 0, 18),
                Stream.of(10, 12, 14, 15, 17, 19).map(firefighters::get).collect(Collectors.toList())
        );
        val incident5Deployment2Vehicle2 = new AppIncidentDeploymentVehicle(15,
                vehicles.get(3),
                LocalDateTime.of(2025, 6, 26, 22, 6),
                LocalDateTime.of(2025, 6, 6, 5, 33),
                Stream.of(11, 13, 16, 18).map(firefighters::get).collect(Collectors.toList())
        );
        val incident5Deployment2 = new AppIncidentDeployment(11,
                LocalDateTime.of(2025, 6, 26, 22, 2),
                List.of(incident5Deployment2Vehicle1, incident5Deployment2Vehicle2)
        );
        val incident5Deployment3Vehicle1 = new AppIncidentDeploymentVehicle(16,
                vehicles.get(7),
                LocalDateTime.of(2025, 6, 26, 22, 6),
                LocalDateTime.of(2025, 6, 6, 0, 25),
                Stream.of(30, 31, 32, 34, 36, 38).map(firefighters::get).collect(Collectors.toList())
        );
        val incident5Deployment3 = new AppIncidentDeployment(12,
                LocalDateTime.of(2025, 6, 26, 22, 2),
                List.of(incident5Deployment3Vehicle1)
        );
        val incident5 = new AppIncident(5, false, processedReports.get(4), List.of(incident5Deployment1, incident5Deployment2, incident5Deployment3));
        incident5.addDeployment(incident5Deployment1);
        units.getFirst().addDeployment(incident5Deployment1);
        incident5.addDeployment(incident5Deployment2);
        units.get(1).addDeployment(incident5Deployment2);
        incident5.addDeployment(incident5Deployment3);
        units.get(3).addDeployment(incident5Deployment3);

        val incident6Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(17,
                vehicles.get(0),
                LocalDateTime.of(2024, 1, 2, 16, 32),
                LocalDateTime.of(2024, 1, 2, 17, 40),
                Stream.of(0, 1, 3, 5, 7, 9).map(firefighters::get).collect(Collectors.toList())
        );
        val incident6Deployment1 = new AppIncidentDeployment(13,
                LocalDateTime.of(2024, 1, 2, 16, 27),
                List.of(incident6Deployment1Vehicle1)
        );
        val incident6 = new AppIncident(6, false, processedReports.get(5), List.of(incident6Deployment1));
        incident6.addDeployment(incident6Deployment1);
        units.getFirst().addDeployment(incident6Deployment1);

        val incident7Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(18,
                vehicles.get(1),
                LocalDateTime.of(2024, 1, 2, 16, 6),
                LocalDateTime.of(2024, 1, 2, 17, 25),
                Stream.of(0, 2, 3, 5, 7, 8).map(firefighters::get).collect(Collectors.toList())
        );
        val incident7Deployment1 = new AppIncidentDeployment(14,
                LocalDateTime.of(2024, 1, 16, 16, 1),
                List.of(incident7Deployment1Vehicle1)
        );
        val incident7Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(19,
                vehicles.get(2),
                LocalDateTime.of(2024, 1, 2, 16, 5),
                LocalDateTime.of(2024, 1, 2, 17, 40),
                Stream.of(10, 12, 13, 15, 17, 19).map(firefighters::get).collect(Collectors.toList())
        );
        val incident7Deployment2 = new AppIncidentDeployment(15,
                LocalDateTime.of(2024, 1, 16, 16, 1),
                List.of(incident7Deployment2Vehicle1)
        );
        val incident7 = new AppIncident(7, false, processedReports.get(6), List.of(incident7Deployment1, incident7Deployment2));
        incident7.addDeployment(incident7Deployment1);
        units.getFirst().addDeployment(incident7Deployment1);
        incident7.addDeployment(incident7Deployment2);
        units.get(1).addDeployment(incident7Deployment2);

        val incident8Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(20,
                vehicles.get(1),
                LocalDateTime.of(2024, 3, 1, 21, 29),
                LocalDateTime.of(2024, 3, 1, 22, 29),
                Stream.of(0, 1, 4, 6, 8, 9).map(firefighters::get).collect(Collectors.toList())
        );
        val incident8Deployment1 = new AppIncidentDeployment(16,
                LocalDateTime.of(2024, 3, 1, 21, 23),
                List.of(incident8Deployment1Vehicle1)
        );
        val incident8Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(21,
                vehicles.get(2),
                LocalDateTime.of(2024, 3, 1, 21, 25),
                LocalDateTime.of(2024, 3, 1, 22, 30),
                Stream.of(10, 11, 13, 15, 17, 18).map(firefighters::get).collect(Collectors.toList())
        );
        val incident8Deployment2Vehicle2 = new AppIncidentDeploymentVehicle(22,
                vehicles.get(3),
                LocalDateTime.of(2024, 3, 1, 21, 28),
                LocalDateTime.of(2024, 3, 1, 22, 30),
                Stream.of(12, 14, 16, 19).map(firefighters::get).collect(Collectors.toList())
        );
        val incident8Deployment2 = new AppIncidentDeployment(17,
                LocalDateTime.of(2024, 3, 1, 21, 23),
                List.of(incident8Deployment2Vehicle1, incident8Deployment2Vehicle2)
        );
        val incident8Deployment3Vehicle1 = new AppIncidentDeploymentVehicle(23,
                vehicles.get(7),
                LocalDateTime.of(2024, 3, 1, 21, 23),
                LocalDateTime.of(2024, 3, 1, 22, 59),
                Stream.of(30, 31, 32, 34, 36, 37).map(firefighters::get).collect(Collectors.toList())
        );
        val incident8Deployment3 = new AppIncidentDeployment(18,
                LocalDateTime.of(2024, 3, 1, 21, 20),
                List.of(incident8Deployment3Vehicle1)
        );
        val incident8Deployment4Vehicle1 = new AppIncidentDeploymentVehicle(24,
                vehicles.get(5),
                LocalDateTime.of(2024, 3, 1, 21, 24),
                LocalDateTime.of(2024, 3, 1, 22, 55),
                Stream.of(21, 22, 23, 25, 28).map(firefighters::get).collect(Collectors.toList())
        );
        val incident8Deployment4Vehicle2 = new AppIncidentDeploymentVehicle(25,
                vehicles.get(6),
                LocalDateTime.of(2024, 3, 1, 21, 25),
                LocalDateTime.of(2024, 3, 1, 22, 55),
                Stream.of(20, 24, 26, 27).map(firefighters::get).collect(Collectors.toList())
        );
        val incident8Deployment4 = new AppIncidentDeployment(19,
                LocalDateTime.of(2024, 3, 1, 21, 20),
                List.of(incident8Deployment4Vehicle1, incident8Deployment4Vehicle2)
        );
        val incident8 = new AppIncident(8, false, processedReports.get(7), List.of(incident8Deployment1, incident8Deployment2, incident8Deployment3, incident8Deployment4));
        incident8.addDeployment(incident8Deployment1);
        units.getFirst().addDeployment(incident8Deployment1);
        incident8.addDeployment(incident8Deployment2);
        units.get(1).addDeployment(incident8Deployment2);
        incident8.addDeployment(incident8Deployment3);
        units.get(3).addDeployment(incident8Deployment3);
        incident8.addDeployment(incident8Deployment4);
        units.get(2).addDeployment(incident8Deployment4);

        val incident9Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(26,
                vehicles.get(1),
                LocalDateTime.of(2024, 3, 17, 16, 45),
                LocalDateTime.of(2024, 3, 17, 19, 5),
                Stream.of(0, 4, 6, 8, 9).map(firefighters::get).collect(Collectors.toList())
        );
        val incident9Deployment1 = new AppIncidentDeployment(20,
                LocalDateTime.of(2024, 3, 17, 16, 42),
                List.of(incident9Deployment1Vehicle1)
        );
        val incident9Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(27,
                vehicles.get(2),
                LocalDateTime.of(2024, 3, 17, 16, 45),
                LocalDateTime.of(2024, 3, 17, 19, 15),
                Stream.of(10, 11, 15, 17, 18).map(firefighters::get).collect(Collectors.toList())
        );
        val incident9Deployment2Vehicle2 = new AppIncidentDeploymentVehicle(28,
                vehicles.get(3),
                LocalDateTime.of(2024, 3, 17, 16, 47),
                LocalDateTime.of(2024, 3, 17, 19, 15),
                Stream.of(12, 14, 16, 19).map(firefighters::get).collect(Collectors.toList())
        );
        val incident9Deployment2 = new AppIncidentDeployment(21,
                LocalDateTime.of(2024, 3, 17, 16, 42),
                List.of(incident9Deployment2Vehicle1, incident9Deployment2Vehicle2)
        );
        val incident9Deployment3Vehicle1 = new AppIncidentDeploymentVehicle(29,
                vehicles.get(7),
                LocalDateTime.of(2024, 3, 17, 16, 46),
                LocalDateTime.of(2024, 3, 17, 19, 17),
                Stream.of(31, 32, 34, 36, 37, 39).map(firefighters::get).collect(Collectors.toList())
        );
        val incident9Deployment3 = new AppIncidentDeployment(22,
                LocalDateTime.of(2024, 3, 17, 16, 42),
                List.of(incident9Deployment3Vehicle1)
        );
        val incident9Deployment4Vehicle1 = new AppIncidentDeploymentVehicle(30,
                vehicles.get(5),
                LocalDateTime.of(2024, 3, 17, 16, 48),
                LocalDateTime.of(2024, 3, 17, 19, 15),
                Stream.of(20, 21, 22, 23, 27, 28).map(firefighters::get).collect(Collectors.toList())
        );
        val incident9Deployment4 = new AppIncidentDeployment(23,
                LocalDateTime.of(2024, 3, 17, 16, 43),
                List.of(incident9Deployment4Vehicle1)
        );
        val incident9 = new AppIncident(9, false, processedReports.get(8), List.of(incident9Deployment1, incident9Deployment2, incident9Deployment3, incident9Deployment4));
        incident9.addDeployment(incident9Deployment1);
        units.getFirst().addDeployment(incident9Deployment1);
        incident9.addDeployment(incident9Deployment2);
        units.get(1).addDeployment(incident9Deployment2);
        incident9.addDeployment(incident9Deployment3);
        units.get(3).addDeployment(incident9Deployment3);
        incident9.addDeployment(incident9Deployment4);
        units.get(2).addDeployment(incident9Deployment4);

        val incident10Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(31,
                vehicles.get(0),
                LocalDateTime.of(2024, 6, 25, 19, 5),
                LocalDateTime.of(2024, 6, 25, 19, 46),
                Stream.of(0, 1, 2, 6, 7).map(firefighters::get).collect(Collectors.toList())
        );
        val incident10Deployment1 = new AppIncidentDeployment(24,
                LocalDateTime.of(2024, 6, 25, 19, 0),
                List.of(incident10Deployment1Vehicle1)
        );
        val incident10Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(32,
                vehicles.get(4),
                LocalDateTime.of(2024, 6, 25, 19, 4),
                LocalDateTime.of(2024, 6, 25, 19, 59),
                Stream.of(10, 11, 12, 13, 18).map(firefighters::get).collect(Collectors.toList())
        );
        val incident10Deployment2 = new AppIncidentDeployment(25,
                LocalDateTime.of(2024, 6, 25, 19, 0),
                List.of(incident10Deployment2Vehicle1)
        );
        val incident10 = new AppIncident(10, false, processedReports.get(9), List.of(incident10Deployment1, incident10Deployment2));
        incident10.addDeployment(incident10Deployment1);
        units.getFirst().addDeployment(incident10Deployment1);
        incident10.addDeployment(incident10Deployment2);
        units.get(1).addDeployment(incident10Deployment2);

        val incident11Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(33,
                vehicles.get(0),
                LocalDateTime.of(2024, 7, 11, 9, 55),
                LocalDateTime.of(2024, 7, 11, 10, 29),
                Stream.of(0, 1, 3, 4, 5, 9).map(firefighters::get).collect(Collectors.toList())
        );
        val incident11Deployment1 = new AppIncidentDeployment(26,
                LocalDateTime.of(2024, 7, 11, 9, 47),
                List.of(incident11Deployment1Vehicle1)
        );
        val incident11 = new AppIncident(11, false, processedReports.get(10), List.of(incident11Deployment1));
        incident11.addDeployment(incident11Deployment1);
        units.getFirst().addDeployment(incident11Deployment1);

        val incident12Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(34,
                vehicles.get(1),
                LocalDateTime.of(2024, 11, 14, 12, 4),
                LocalDateTime.of(2024, 11, 14, 16, 1),
                Stream.of(0, 1, 4, 6, 8, 9).map(firefighters::get).collect(Collectors.toList())
        );
        val incident12Deployment1 = new AppIncidentDeployment(27,
                LocalDateTime.of(2024, 11, 14, 11, 55),
                List.of(incident12Deployment1Vehicle1)
        );
        val incident12Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(35,
                vehicles.get(2),
                LocalDateTime.of(2024, 11, 14, 11, 58),
                LocalDateTime.of(2024, 11, 14, 16, 10),
                Stream.of(10, 11, 15, 17, 18).map(firefighters::get).collect(Collectors.toList())
        );
        val incident12Deployment2Vehicle2 = new AppIncidentDeploymentVehicle(36,
                vehicles.get(3),
                LocalDateTime.of(2024, 11, 14, 12, 2),
                LocalDateTime.of(2024, 11, 14, 16, 10),
                Stream.of(12, 13, 14, 16, 19).map(firefighters::get).collect(Collectors.toList())
        );
        val incident12Deployment2 = new AppIncidentDeployment(28,
                LocalDateTime.of(2024, 11, 14, 11, 55),
                List.of(incident12Deployment2Vehicle1, incident12Deployment2Vehicle2)
        );
        val incident12Deployment3Vehicle1 = new AppIncidentDeploymentVehicle(37,
                vehicles.get(7),
                LocalDateTime.of(2024, 11, 14, 11, 59),
                LocalDateTime.of(2024, 11, 14, 16, 15),
                Stream.of(31, 33, 34, 36, 37).map(firefighters::get).collect(Collectors.toList())
        );
        val incident12Deployment3 = new AppIncidentDeployment(29,
                LocalDateTime.of(2024, 11, 14, 11, 55),
                List.of(incident12Deployment3Vehicle1)
        );
        val incident12Deployment4Vehicle1 = new AppIncidentDeploymentVehicle(38,
                vehicles.get(5),
                LocalDateTime.of(2024, 11, 14, 12, 7),
                LocalDateTime.of(2024, 11, 14, 16, 23),
                Stream.of(20, 21, 22, 23).map(firefighters::get).collect(Collectors.toList())
        );
        val incident12Deployment4Vehicle2 = new AppIncidentDeploymentVehicle(39,
                vehicles.get(6),
                LocalDateTime.of(2024, 11, 14, 12, 10),
                LocalDateTime.of(2024, 11, 14, 16, 23),
                Stream.of(24, 25, 26, 27, 29).map(firefighters::get).collect(Collectors.toList())
        );
        val incident12Deployment4 = new AppIncidentDeployment(30,
                LocalDateTime.of(2024, 11, 14, 11, 59),
                List.of(incident12Deployment4Vehicle1, incident12Deployment4Vehicle2)
        );
        val incident12 = new AppIncident(12, false, processedReports.get(11), List.of(incident12Deployment1, incident12Deployment2, incident12Deployment3, incident12Deployment4));
        incident12.addDeployment(incident12Deployment1);
        units.getFirst().addDeployment(incident12Deployment1);
        incident12.addDeployment(incident12Deployment2);
        units.get(1).addDeployment(incident12Deployment2);
        incident12.addDeployment(incident12Deployment3);
        units.get(3).addDeployment(incident12Deployment3);
        incident12.addDeployment(incident12Deployment4);
        units.get(2).addDeployment(incident12Deployment4);

        val incident13Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(40,
                vehicles.get(1),
                LocalDateTime.of(2024, 12, 15, 0, 31),
                LocalDateTime.of(2024, 12, 15, 1, 15),
                Stream.of(0, 1, 4, 6, 9).map(firefighters::get).collect(Collectors.toList())
        );
        val incident13Deployment1 = new AppIncidentDeployment(31,
                LocalDateTime.of(2024, 12, 15, 0, 25),
                List.of(incident13Deployment1Vehicle1)
        );
        val incident13 = new AppIncident(13, false, processedReports.get(12), List.of(incident13Deployment1));
        incident13.addDeployment(incident13Deployment1);
        units.getFirst().addDeployment(incident13Deployment1);

        val incident14Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(41,
                vehicles.get(1),
                LocalDateTime.of(2024, 12, 18, 20, 54),
                LocalDateTime.of(2024, 12, 18, 23, 9),
                Stream.of(0, 3, 4, 5, 7).map(firefighters::get).collect(Collectors.toList())
        );
        val incident14Deployment1 = new AppIncidentDeployment(32,
                LocalDateTime.of(2024, 12, 18, 20, 52),
                List.of(incident14Deployment1Vehicle1)
        );
        val incident14Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(42,
                vehicles.get(2),
                LocalDateTime.of(2024, 12, 18, 20, 55),
                LocalDateTime.of(2024, 12, 18, 23, 49),
                Stream.of(10, 11, 15, 17, 18).map(firefighters::get).collect(Collectors.toList())
        );
        val incident14Deployment2Vehicle2 = new AppIncidentDeploymentVehicle(43,
                vehicles.get(3),
                LocalDateTime.of(2024, 12, 18, 20, 58),
                LocalDateTime.of(2024, 12, 18, 23, 49),
                Stream.of(12, 14, 16, 19).map(firefighters::get).collect(Collectors.toList())
        );
        val incident14Deployment2 = new AppIncidentDeployment(33,
                LocalDateTime.of(2024, 12, 18, 20, 52),
                List.of(incident14Deployment2Vehicle1, incident14Deployment2Vehicle2)
        );
        val incident14Deployment3Vehicle1 = new AppIncidentDeploymentVehicle(44,
                vehicles.get(7),
                LocalDateTime.of(2024, 12, 18, 20, 56),
                LocalDateTime.of(2024, 12, 18, 23, 2),
                Stream.of(32, 33, 34, 36, 38, 39).map(firefighters::get).collect(Collectors.toList())
        );
        val incident14Deployment3 = new AppIncidentDeployment(34,
                LocalDateTime.of(2024, 12, 18, 20, 52),
                List.of(incident14Deployment3Vehicle1)
        );
        val incident14 = new AppIncident(14, false, processedReports.get(13), List.of(incident14Deployment1, incident14Deployment2, incident14Deployment3));
        incident14.addDeployment(incident14Deployment1);
        units.getFirst().addDeployment(incident14Deployment1);
        incident14.addDeployment(incident14Deployment2);
        units.get(1).addDeployment(incident14Deployment2);
        incident14.addDeployment(incident14Deployment3);
        units.get(3).addDeployment(incident14Deployment3);
        
        val incident15Deployment1Vehicle1 = new AppIncidentDeploymentVehicle(45,
                vehicles.get(1),
                LocalDateTime.of(2024, 12, 22, 10, 1),
                LocalDateTime.of(2024, 12, 22, 11, 12),
                Stream.of(0, 1, 3, 4, 5, 6).map(firefighters::get).collect(Collectors.toList())
        );
        val incident15Deployment1 = new AppIncidentDeployment(35,
                LocalDateTime.of(2024, 12, 22, 9, 55),
                List.of(incident15Deployment1Vehicle1)
        );
        val incident15Deployment2Vehicle1 = new AppIncidentDeploymentVehicle(46,
                vehicles.get(2),
                LocalDateTime.of(2024, 12, 22, 9, 59),
                LocalDateTime.of(2024, 12, 22, 11, 17),
                Stream.of(10, 11, 12, 17, 19).map(firefighters::get).collect(Collectors.toList())
        );
        val incident15Deployment2 = new AppIncidentDeployment(36,
                LocalDateTime.of(2024, 12, 22, 9, 55),
                List.of(incident15Deployment2Vehicle1)
        );
        val incident15 = new AppIncident(15, false, processedReports.get(14), List.of(incident15Deployment1, incident15Deployment2));
        incident15.addDeployment(incident15Deployment1);
        units.getFirst().addDeployment(incident15Deployment1);
        incident15.addDeployment(incident15Deployment2);
        units.get(1).addDeployment(incident15Deployment2);
        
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