package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.app.entities.AppProcessedReport;
import mskswwmz.f_i_r_e.app.entities.AppRawReport;
import mskswwmz.f_i_r_e.app.services.repositories.ProcessedReportRepository;
import mskswwmz.f_i_r_e.businness.entities.ProcessedReport;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class ProcessedReportService {
    LlmReportClassificationService llmReportClassificationService;
    ProcessedReportRepository processedReportRepository;

    public ProcessedReport createProcessedReport(AppRawReport rawReport) {
        var classificationResult = llmReportClassificationService.classifyDescription(rawReport.getDescription());
        var processedReport = new AppProcessedReport(null, classificationResult.injuries(), rawReport, classificationResult.eventTypes());
        processedReportRepository.save(processedReport);
        return processedReport;
    }
}
