package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import mskswwmz.f_i_r_e.businness.entities.ProcessedReport;
import mskswwmz.f_i_r_e.businness.entities.RawReport;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class ProcessedReportService {
    LlmReportClassificationService llmReportClassificationService;

    public ProcessedReport createProcessedReport(RawReport rawReport) {
        var classificationResult = llmReportClassificationService.classifyDescription(rawReport.getDescription());
        return new ProcessedReport(classificationResult.injuries(), rawReport, classificationResult.eventTypes());
    }
}
