package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Service;

import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.RawReport;
import mskswwmz.f_i_r_e.businness.services.BrigadeEmergencyAssignmentRecommender;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class RecommendationInteractor {
    ComputedArrivalTimeSystem computedArrivalTimeSystem;
    ProcessedUnitService processedUnitService;
    ProcessedReportService processedReportService;
    BrigadeEmergencyAssignmentRecommender recommender;

    public List<ProcessedUnit> getUnitsRankingForReport(RawReport rawReport) {
        val unitsWithEstimatedTravelTime = computedArrivalTimeSystem.getUnitsWithEstimatedTravelDurationMap(rawReport.getLocation());
        val processedUnits = processedUnitService.getProcessedUnits(unitsWithEstimatedTravelTime);
        val processedReport = processedReportService.createProcessedReport(rawReport);

        return recommender.getUnitsRankingForReport(processedReport, processedUnits);
    }
}
