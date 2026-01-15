package mskswwmz.f_i_r_e.web.controllers;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

import mskswwmz.f_i_r_e.app.services.RecommendationInteractor;
import mskswwmz.f_i_r_e.businness.entities.RawReport;
import mskswwmz.f_i_r_e.businness.value.RecommendationResult;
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
    public List<ProcessedUnitModel> getUnitsRankingForReportWebsocket(@Valid RawReportModel reportModel) {
        return processRecommendation(reportModel);
    }

    @PostMapping("/api/recommend")
    @ResponseBody
    public List<ProcessedUnitModel> getUnitsRankingForReportHttp(@RequestBody @Valid RawReportModel reportModel) {
        return processRecommendation(reportModel);
    }

    private List<ProcessedUnitModel> processRecommendation(RawReportModel reportModel) {
        RawReport report = ModelMapper.toRawReport(reportModel);

        RecommendationResult recommendationResult = recommendationInteractor.getUnitsRankingForReport(report);
        simpMessagingTemplate.convertAndSend(
                "/topic/recommendation", ModelMapper.toProcessedUnitModelList(recommendationResult.ranking())
        );

        val ranking = new ArrayList<>(recommendationResult.ranking());
        int offset = unitsLimit;

        for (int i = 0; i < loopLimit && !recommendationResult.notCoveredVehicleTypes().isEmpty(); i++) {
            recommendationResult = recommendationInteractor.getAdditionalUnits(
                    report.getLocation(), recommendationResult.notCoveredVehicleTypes(), offset, report.getReportTime().toLocalTime()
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
