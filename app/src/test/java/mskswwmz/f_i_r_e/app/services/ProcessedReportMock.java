package mskswwmz.f_i_r_e.app.services;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.util.ArrayList;

import mskswwmz.f_i_r_e.app.entities.AppProcessedReport;
import mskswwmz.f_i_r_e.businness.value.ClassificationResult;
import mskswwmz.f_i_r_e.businness.value.IncidentLocationCategory;

@UtilityClass
class ProcessedReportMock {
    public ArrayList<AppProcessedReport> getMockedProcessedReports() {
        val processedReports = new ArrayList<AppProcessedReport>();
        val rawReports = RawReportMock.getMockedRawReports();

        val processedReport1 = new AppProcessedReport(1, rawReports.get(0), new ClassificationResult(false, false, false, false, null));
        val processedReport2 = new AppProcessedReport(2, rawReports.get(1), new ClassificationResult(true, false, null, null, IncidentLocationCategory.C));
        val processedReport3 = new AppProcessedReport(3, rawReports.get(2), new ClassificationResult(false, false, false, false, null));
        val processedReport4 = new AppProcessedReport(4, rawReports.get(3), new ClassificationResult(true, false, null, null, IncidentLocationCategory.B));
        val processedReport5 = new AppProcessedReport(5, rawReports.get(4), new ClassificationResult(true, false, null, null, IncidentLocationCategory.C));
        val processedReport6 = new AppProcessedReport(6, rawReports.get(5), new ClassificationResult(false, false, false, false, null));
        val processedReport7 = new AppProcessedReport(7, rawReports.get(6), new ClassificationResult(true, false, null, null, IncidentLocationCategory.A));
        val processedReport8 = new AppProcessedReport(8, rawReports.get(7), new ClassificationResult(true, true, null, null, IncidentLocationCategory.A));
        val processedReport9 = new AppProcessedReport(9, rawReports.get(8), new ClassificationResult(true, false, null, null, IncidentLocationCategory.A));
        val processedReport10 = new AppProcessedReport(10, rawReports.get(9), new ClassificationResult(false, false, false, false, null));
        val processedReport11 = new AppProcessedReport(11, rawReports.get(10), new ClassificationResult(false, false, false, false, null));
        val processedReport12 = new AppProcessedReport(12, rawReports.get(11), new ClassificationResult(true, true, null, null, IncidentLocationCategory.B));
        val processedReport13 = new AppProcessedReport(13, rawReports.get(12), new ClassificationResult(true, false, null, null, IncidentLocationCategory.C));
        val processedReport14 = new AppProcessedReport(14, rawReports.get(13), new ClassificationResult(true, false, null, null, IncidentLocationCategory.C));
        val processedReport15 = new AppProcessedReport(15, rawReports.get(14), new ClassificationResult(true, false, null, null, IncidentLocationCategory.A));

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