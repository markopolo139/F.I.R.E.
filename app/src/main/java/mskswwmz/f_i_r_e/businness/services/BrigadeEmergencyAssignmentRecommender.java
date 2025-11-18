package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.businness.entities.ProcessedReport;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;

import java.util.Comparator;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class BrigadeEmergencyAssignmentRecommender {
    int rankingSize;

    public List<ProcessedUnit> getUnitsRankingForReport(ProcessedReport processedReport, List<ProcessedUnit> processedUnits) {
        return processedUnits.stream()
                .sorted(Comparator.comparing(ProcessedUnit::estimatedTravelDuration))
                .limit(rankingSize)
                .toList();
    }
}
