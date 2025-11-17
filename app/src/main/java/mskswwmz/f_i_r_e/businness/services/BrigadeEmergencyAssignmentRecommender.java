package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.businness.entities.ProcessedReport;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.businness.value.RankedUnit;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class BrigadeEmergencyAssignmentRecommender {
    int rankingSize;

    public List<RankedUnit> getUnitsRankingForReport(ProcessedReport processedReport, List<ProcessedUnit> processedUnits) {
        var topUnits = processedUnits.stream()
                .sorted(Comparator.comparing(ProcessedUnit::estimatedTravelDuration))
                .limit(rankingSize)
                .toList();

        List<RankedUnit> rankedUnitList = new ArrayList<>();
        for (int i = 0; i < topUnits.size(); i++) {
            ProcessedUnit unit = topUnits.get(i);
            var rank = i + 1;
            rankedUnitList.add(new RankedUnit(unit, rank));
        }

        return rankedUnitList;
    }
}
