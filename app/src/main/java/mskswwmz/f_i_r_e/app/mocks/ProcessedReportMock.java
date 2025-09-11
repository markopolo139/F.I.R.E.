package mskswwmz.f_i_r_e.app.mocks;

import mskswwmz.f_i_r_e.app.persistence.entities.ProcessedReport;
import mskswwmz.f_i_r_e.app.persistence.entities.RawReport;
import mskswwmz.f_i_r_e.businness.value.CasualtyQuantity;
import mskswwmz.f_i_r_e.businness.value.IncidentType;

import java.util.ArrayList;
import java.util.Set;

public class ProcessedReportMock {
    public static ArrayList<ProcessedReport> getMockedProcessedReports() {
        ArrayList<ProcessedReport> processedReports = new ArrayList<>();
        ArrayList<RawReport> rawReports = RawReportMock.getMockedRawReports();

        ProcessedReport processedReport1 = new ProcessedReport(1, CasualtyQuantity.ONE, rawReports.get(0), Set.of(IncidentType.MEDICAL, IncidentType.TRAFFIC_ACCIDENT));
        ProcessedReport processedReport2 = new ProcessedReport(2, CasualtyQuantity.ZERO, rawReports.get(1), Set.of(IncidentType.WILDLAND_FIRE));
        ProcessedReport processedReport3 = new ProcessedReport(3, CasualtyQuantity.ONE, rawReports.get(2), Set.of(IncidentType.MEDICAL, IncidentType.TRAFFIC_ACCIDENT));
        ProcessedReport processedReport4 = new ProcessedReport(4, CasualtyQuantity.NO_INFO, rawReports.get(3), Set.of(IncidentType.STRUCTURE_FIRE));
        ProcessedReport processedReport5 = new ProcessedReport(5, CasualtyQuantity.ZERO, rawReports.get(4), Set.of(IncidentType.WILDLAND_FIRE));
        ProcessedReport processedReport6 = new ProcessedReport(6, CasualtyQuantity.ZERO, rawReports.get(5), Set.of(IncidentType.FLOOD));
        ProcessedReport processedReport7 = new ProcessedReport(7, CasualtyQuantity.NO_INFO, rawReports.get(6), Set.of(IncidentType.STRUCTURE_FIRE));
        ProcessedReport processedReport8 = new ProcessedReport(8, CasualtyQuantity.NO_INFO, rawReports.get(7), Set.of(IncidentType.STRUCTURE_FIRE));
        ProcessedReport processedReport9 = new ProcessedReport(9, CasualtyQuantity.NO_INFO, rawReports.get(8), Set.of(IncidentType.STRUCTURE_FIRE));
        ProcessedReport processedReport10 = new ProcessedReport(10, CasualtyQuantity.ONE, rawReports.get(9), Set.of(IncidentType.MEDICAL));
        ProcessedReport processedReport11 = new ProcessedReport(11, CasualtyQuantity.ZERO, rawReports.get(10), Set.of(IncidentType.WINDFALL));
        ProcessedReport processedReport12 = new ProcessedReport(12, CasualtyQuantity.NO_INFO, rawReports.get(11), Set.of(IncidentType.STRUCTURE_FIRE));
        ProcessedReport processedReport13 = new ProcessedReport(13, CasualtyQuantity.ZERO, rawReports.get(12), Set.of(IncidentType.WILDLAND_FIRE));
        ProcessedReport processedReport14 = new ProcessedReport(14, CasualtyQuantity.ZERO, rawReports.get(13), Set.of(IncidentType.WILDLAND_FIRE));
        ProcessedReport processedReport15 = new ProcessedReport(15, CasualtyQuantity.NO_INFO, rawReports.get(14), Set.of(IncidentType.STRUCTURE_FIRE));

        processedReports.add(processedReport1);
        processedReports.add(processedReport2);
        processedReports.add(processedReport3);
        processedReports.add(processedReport4);
        processedReports.add(processedReport5);
        processedReports.add(processedReport6);
        processedReports.add(processedReport7);
        processedReports.add(processedReport8);
        processedReports.add(processedReport9);
        processedReports.add(processedReport10);
        processedReports.add(processedReport11);
        processedReports.add(processedReport12);
        processedReports.add(processedReport13);
        processedReports.add(processedReport14);
        processedReports.add(processedReport15);
        return processedReports;
    }
}