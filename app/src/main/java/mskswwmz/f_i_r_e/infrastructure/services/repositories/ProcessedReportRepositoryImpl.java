package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

import mskswwmz.f_i_r_e.app.entities.AppProcessedReport;
import mskswwmz.f_i_r_e.app.services.repositories.ProcessedReportRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.ProcessedReportJPARepository;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class ProcessedReportRepositoryImpl implements ProcessedReportRepository {
    ProcessedReportJPARepository processedReportJPARepository;

    @Override
    public void save(AppProcessedReport processedReport) {
        processedReportJPARepository.save(EntityConverter.processedReportToEntity(processedReport));
    }
}
