package mskswwmz.f_i_r_e.app.services;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.util.ArrayList;
import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppProcessedReport;
import mskswwmz.f_i_r_e.businness.value.CasualtyQuantity;
import mskswwmz.f_i_r_e.businness.value.IncidentType;

@UtilityClass
class ProcessedReportMock {
    public ArrayList<AppProcessedReport> getMockedProcessedReports() {
        val processedReports = new ArrayList<AppProcessedReport>();
        val rawReports = RawReportMock.getMockedRawReports();

        val processedReport1 = new AppProcessedReport(1, CasualtyQuantity.ONE, rawReports.get(0), List.of(IncidentType.MEDICAL, IncidentType.TRAFFIC_ACCIDENT));
        val processedReport2 = new AppProcessedReport(2, CasualtyQuantity.ZERO, rawReports.get(1), List.of(IncidentType.WILDLAND_FIRE));
        val processedReport3 = new AppProcessedReport(3, CasualtyQuantity.ONE, rawReports.get(2), List.of(IncidentType.MEDICAL, IncidentType.TRAFFIC_ACCIDENT));
        val processedReport4 = new AppProcessedReport(4, CasualtyQuantity.NO_INFO, rawReports.get(3), List.of(IncidentType.STRUCTURE_FIRE));
        val processedReport5 = new AppProcessedReport(5, CasualtyQuantity.ZERO, rawReports.get(4), List.of(IncidentType.WILDLAND_FIRE));
        val processedReport6 = new AppProcessedReport(6, CasualtyQuantity.ZERO, rawReports.get(5), List.of(IncidentType.FLOOD));
        val processedReport7 = new AppProcessedReport(7, CasualtyQuantity.NO_INFO, rawReports.get(6), List.of(IncidentType.STRUCTURE_FIRE));
        val processedReport8 = new AppProcessedReport(8, CasualtyQuantity.NO_INFO, rawReports.get(7), List.of(IncidentType.STRUCTURE_FIRE));
        val processedReport9 = new AppProcessedReport(9, CasualtyQuantity.NO_INFO, rawReports.get(8), List.of(IncidentType.STRUCTURE_FIRE));
        val processedReport10 = new AppProcessedReport(10, CasualtyQuantity.ONE, rawReports.get(9), List.of(IncidentType.MEDICAL));
        val processedReport11 = new AppProcessedReport(11, CasualtyQuantity.ZERO, rawReports.get(10), List.of(IncidentType.WINDFALL));
        val processedReport12 = new AppProcessedReport(12, CasualtyQuantity.NO_INFO, rawReports.get(11), List.of(IncidentType.STRUCTURE_FIRE));
        val processedReport13 = new AppProcessedReport(13, CasualtyQuantity.ZERO, rawReports.get(12), List.of(IncidentType.WILDLAND_FIRE));
        val processedReport14 = new AppProcessedReport(14, CasualtyQuantity.ZERO, rawReports.get(13), List.of(IncidentType.WILDLAND_FIRE));
        val processedReport15 = new AppProcessedReport(15, CasualtyQuantity.NO_INFO, rawReports.get(14), List.of(IncidentType.STRUCTURE_FIRE));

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