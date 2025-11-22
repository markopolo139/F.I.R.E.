package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import net.logstash.logback.marker.Markers;
import org.springframework.stereotype.Service;

import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.RawReport;
import mskswwmz.f_i_r_e.businness.services.BrigadeEmergencyAssignmentRecommender;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class RecommendationInteractor {
    ComputedArrivalTimeSystem computedArrivalTimeSystem;
    ProcessedUnitService processedUnitService;
    ProcessedReportService processedReportService;
    BrigadeEmergencyAssignmentRecommender recommender;

    public List<ProcessedUnit> getUnitsRankingForReport(RawReport rawReport) {
        log.info(Markers.append("rawReport", rawReport), "Raw Report");
        val unitsWithEstimatedTravelTime = computedArrivalTimeSystem.getUnitsWithEstimatedTravelDurationMap(rawReport.getLocation());
        log.info(Markers.append("unitsWithEstimatedTravelTime", unitsWithEstimatedTravelTime), "Units With Estimated Travel Time");
        val processedUnits = processedUnitService.getProcessedUnits(unitsWithEstimatedTravelTime);
        log.info(Markers.append("processedUnits", processedUnits), "Processed Units");
        val processedReport = processedReportService.createProcessedReport(rawReport);
        log.info(Markers.append("processedReport", processedReport), "Processed Report");

        return recommender.getUnitsRankingForReport(processedReport, processedUnits);
    }
}
