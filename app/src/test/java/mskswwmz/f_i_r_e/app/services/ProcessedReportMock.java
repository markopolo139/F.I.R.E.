package mskswwmz.f_i_r_e.app.services;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.util.ArrayList;

import mskswwmz.f_i_r_e.businness.entities.ProcessedReport;
import mskswwmz.f_i_r_e.businness.value.ClassificationResult;
import mskswwmz.f_i_r_e.businness.value.IncidentLocationCategory;

@UtilityClass
class ProcessedReportMock {
    public ArrayList<ProcessedReport> getMockedProcessedReports() {
        val processedReports = new ArrayList<ProcessedReport>();
        val rawReports = RawReportMock.getMockedRawReports();

        val processedReport1 = new ProcessedReport(rawReports.get(0), new ClassificationResult(false, false, false, false, null));
        val processedReport2 = new ProcessedReport(rawReports.get(1), new ClassificationResult(true, false, null, null, IncidentLocationCategory.C));
        val processedReport3 = new ProcessedReport(rawReports.get(2), new ClassificationResult(false, false, false, false, null));
        val processedReport4 = new ProcessedReport(rawReports.get(3), new ClassificationResult(true, false, null, null, IncidentLocationCategory.B));
        val processedReport5 = new ProcessedReport(rawReports.get(4), new ClassificationResult(true, false, null, null, IncidentLocationCategory.C));
        val processedReport6 = new ProcessedReport(rawReports.get(5), new ClassificationResult(false, false, false, false, null));
        val processedReport7 = new ProcessedReport(rawReports.get(6), new ClassificationResult(true, false, null, null, IncidentLocationCategory.A));
        val processedReport8 = new ProcessedReport(rawReports.get(7), new ClassificationResult(true, true, null, null, IncidentLocationCategory.A));
        val processedReport9 = new ProcessedReport(rawReports.get(8), new ClassificationResult(true, false, null, null, IncidentLocationCategory.A));
        val processedReport10 = new ProcessedReport(rawReports.get(9), new ClassificationResult(false, false, false, false, null));
        val processedReport11 = new ProcessedReport(rawReports.get(10), new ClassificationResult(false, false, false, false, null));
        val processedReport12 = new ProcessedReport(rawReports.get(11), new ClassificationResult(true, true, null, null, IncidentLocationCategory.B));
        val processedReport13 = new ProcessedReport(rawReports.get(12), new ClassificationResult(true, false, null, null, IncidentLocationCategory.C));
        val processedReport14 = new ProcessedReport(rawReports.get(13), new ClassificationResult(true, false, null, null, IncidentLocationCategory.C));
        val processedReport15 = new ProcessedReport(rawReports.get(14), new ClassificationResult(true, false, null, null, IncidentLocationCategory.A));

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