package mskswwmz.f_i_r_e.app.mocks;

import mskswwmz.f_i_r_e.app.persistence.entities.Incident;
import mskswwmz.f_i_r_e.app.persistence.entities.ProcessedReport;

import java.util.ArrayList;
import java.util.HashSet;

public class IncidentMock {
    public static ArrayList<Incident> getMockedIncidents() {
        ArrayList<Incident> incidents = new ArrayList<>();
        ArrayList<ProcessedReport> processedReports = ProcessedReportMock.getMockedProcessedReports();

        Incident incident1 = new Incident(1, false, processedReports.get(0), new HashSet<>());
        Incident incident2 = new Incident(2, false, processedReports.get(1), new HashSet<>());
        Incident incident3 = new Incident(3, false, processedReports.get(2), new HashSet<>());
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