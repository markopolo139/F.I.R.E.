package mskswwmz.f_i_r_e.web.controllers;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;

import mskswwmz.f_i_r_e.app.services.RecommendationInteractor;
import mskswwmz.f_i_r_e.businness.entities.RawReport;
import mskswwmz.f_i_r_e.businness.entities.RecommendationResult;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.web.models.ModelMapper;
import mskswwmz.f_i_r_e.web.models.request.RawReportModel;
import mskswwmz.f_i_r_e.web.models.response.ProcessedUnitModel;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Controller
public class RecommendationController {

    RecommendationInteractor recommendationInteractor;
    SimpMessagingTemplate simpMessagingTemplate;
    int unitsLimit;
    int loopLimit;

    public RecommendationController(
            RecommendationInteractor recommendationInteractor, SimpMessagingTemplate simpMessagingTemplate,
            @Value("${cats.units.limit}") int unitsLimit, @Value("${recommender.additional.units.search.loop.limit}") int loopLimit
    ) {
        this.recommendationInteractor = recommendationInteractor;
        this.simpMessagingTemplate = simpMessagingTemplate;
        this.unitsLimit = unitsLimit;
        this.loopLimit = loopLimit;
    }

    @MessageMapping("/recommend")
    @SendTo("/topic/recommendation/final")
    public List<ProcessedUnitModel> getUnitsRankingForReport(@Valid RawReportModel reportModel) {
        RawReport report = ModelMapper.toRawReport(reportModel);

        RecommendationResult recommendationResult = recommendationInteractor.getUnitsRankingForReport(report);
        simpMessagingTemplate.convertAndSend(
                "/topic/recommendation", ModelMapper.toProcessedUnitModelList(recommendationResult.ranking())
        );

        List<ProcessedUnit> ranking = new ArrayList<>(recommendationResult.ranking());
        int offset = unitsLimit;

        for (int i = 0; i < loopLimit && !recommendationResult.notCoveredVehicles().isEmpty(); i++) {
            recommendationResult = recommendationInteractor.getAdditionalUnits(
                    report.getLocation(), recommendationResult.notCoveredVehicles(), offset, report.getReportTime().toLocalTime()
            );

            if (!recommendationResult.ranking().isEmpty()) {
                simpMessagingTemplate.convertAndSend(
                        "/topic/recommendation", ModelMapper.toProcessedUnitModelList(recommendationResult.ranking())
                );
                ranking.addAll(recommendationResult.ranking());
            }

            offset += unitsLimit;
        }

        return ModelMapper.toProcessedUnitModelList(ranking);
    }

}
