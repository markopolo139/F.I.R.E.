package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import net.logstash.logback.marker.Markers;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.RawReport;
import mskswwmz.f_i_r_e.businness.entities.RecommendationResult;
import mskswwmz.f_i_r_e.businness.services.BrigadeEmergencyAssignmentRecommender;
import mskswwmz.f_i_r_e.businness.services.ReportClassificationToVehicleTypesMapper;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class RecommendationInteractor {
    ComputedArrivalTimeSystem computedArrivalTimeSystem;
    ProcessedUnitService processedUnitService;
    ProcessedReportService processedReportService;
    BrigadeEmergencyAssignmentRecommender recommender;
    ReportClassificationToVehicleTypesMapper reportClassificationToVehicleTypesMapper;

    public RecommendationResult getUnitsRankingForReport(RawReport rawReport) {
        log.info(Markers.append("rawReport", rawReport), "Raw Report");
        val unitsWithEstimatedTravelTime = computedArrivalTimeSystem.getUnitsWithEstimatedTravelDurationMap(rawReport.getLocation());
        log.info(Markers.append("unitsWithEstimatedTravelTime", unitsWithEstimatedTravelTime), "Units With Estimated Travel Time");
        val processedUnits = processedUnitService.getProcessedUnits(unitsWithEstimatedTravelTime);
        log.info(Markers.append("processedUnits", processedUnits), "Processed Units");
        val processedReport = processedReportService.createProcessedReport(rawReport);
        log.info(Markers.append("processedReport", processedReport), "Processed Report");
        val requiredVehicleTypes = reportClassificationToVehicleTypesMapper.mapReportClassificationToVehicleTypes(processedReport.getClassificationResult());
        log.info(Markers.append("requiredVehicleTypes", requiredVehicleTypes), "Required Vehicle Types");

        return recommender.getUnitsRankingForReport(
                requiredVehicleTypes, processedUnits, TimeSlot.fromTime(rawReport.getReportTime().toLocalTime()), true
        );
    }

    public RecommendationResult getAdditionalUnits(
            String location, List<VehicleType> notCoveredVehicleTypes, int offset, LocalTime reportTime
    ) {
        val unitsWithEstimatedTravelTime = computedArrivalTimeSystem.getUnitsWithEstimatedTravelDurationMap(location, offset);
        val processedUnits = processedUnitService.getProcessedUnits(unitsWithEstimatedTravelTime);

        return recommender.getUnitsRankingForReport(
                notCoveredVehicleTypes, processedUnits, TimeSlot.fromTime(reportTime), false
        );
    }
}
