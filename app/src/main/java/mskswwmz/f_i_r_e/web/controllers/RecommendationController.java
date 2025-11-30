package mskswwmz.f_i_r_e.web.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

import mskswwmz.f_i_r_e.app.services.RecommendationInteractor;
import mskswwmz.f_i_r_e.businness.entities.RawReport;
import mskswwmz.f_i_r_e.businness.entities.RecommendationResult;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.web.models.ModelMapper;
import mskswwmz.f_i_r_e.web.models.request.RawReportModel;
import mskswwmz.f_i_r_e.web.models.response.ProcessedUnitModel;

@Controller
@AllArgsConstructor
public class RecommendationController {

    RecommendationInteractor recommendationInteractor;
    SimpMessagingTemplate simpMessagingTemplate;

    @MessageMapping("/recommend")
    @SendTo("/topic/recommendation/final")
    public List<ProcessedUnitModel> getUnitsRankingForReport(
            @RequestBody @Valid RawReportModel reportModel, @Value("cats.units.limit") int unitsLimit,
            @Value("recommender.additional.units.search.loop.limit") int loopLimit
    ) {
        RawReport report = ModelMapper.toRawReport(reportModel);

        RecommendationResult recommendationResult = recommendationInteractor.getUnitsRankingForReport(report);
        simpMessagingTemplate.convertAndSend(
                "/topic/recommendation", ModelMapper.toProcessedUnitModelList(recommendationResult.ranking())
        );

        List<ProcessedUnit> ranking = new ArrayList<>(recommendationResult.ranking());
        int offset = unitsLimit;

        for (int i = 0; i < loopLimit && !recommendationResult.notCoveredVehicles().isEmpty(); i++) {
            recommendationResult = recommendationInteractor.getAdditionalUnits(report.getLocation(), recommendationResult.notCoveredVehicles(), offset);

            if (!recommendationResult.ranking().isEmpty()) {
                simpMessagingTemplate.convertAndSend(
                        "/topic/recommendation", ModelMapper.toProcessedUnitModelList(recommendationResult.ranking())
                );
            }

            offset += unitsLimit;
        }

        return ModelMapper.toProcessedUnitModelList(ranking);
    }

}
