package mskswwmz.f_i_r_e.web.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppRawReport;
import mskswwmz.f_i_r_e.app.services.RecommendationInteractor;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.web.models.ModelMapper;
import mskswwmz.f_i_r_e.web.models.request.RawReportModel;
import mskswwmz.f_i_r_e.web.models.response.ProcessedUnitModel;

@RestController
@CrossOrigin
@RequestMapping("/recommend")
@AllArgsConstructor
public class RecommendationController {

    RecommendationInteractor recommendationInteractor;

    @GetMapping
    public List<ProcessedUnitModel> getUnitsRankingForReport(@RequestBody @Valid RawReportModel reportModel) {
        AppRawReport report = ModelMapper.toAppRawReport(reportModel);
        List<ProcessedUnit> processedUnits = recommendationInteractor.getUnitsRankingForReport(report);
        return ModelMapper.toProcessedUnitModelList(processedUnits);
    }

}
