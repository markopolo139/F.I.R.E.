package mskswwmz.f_i_r_e.web.models;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.util.List;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.businness.entities.RawReport;
import mskswwmz.f_i_r_e.businness.entities.Unit;
import mskswwmz.f_i_r_e.businness.value.RankingUnit;
import mskswwmz.f_i_r_e.businness.value.VehicleType;
import mskswwmz.f_i_r_e.web.models.request.RawReportModel;
import mskswwmz.f_i_r_e.web.models.response.ProcessedUnitModel;
import mskswwmz.f_i_r_e.web.models.response.UnitModel;

@UtilityClass
public class ModelMapper {

    public RawReport toRawReport(RawReportModel model) {
        return new RawReport(
                model.reportTime(),
                model.location(),
                model.description()
        );
    }

    public ProcessedUnitModel toProcessedUnitModel(RankingUnit rankingUnit) {
        val processedUnit = rankingUnit.processedUnit();
        UnitModel unitModel = toUnitModel(processedUnit.unit());
        List<VehicleType> vehicleTypes = processedUnit.vehicleTypesWithVehicleId().values().stream().sorted().toList();

        return new ProcessedUnitModel(
                unitModel,
                rankingUnit.selectedVehicle(),
                processedUnit.estimatedTravelDuration().toSeconds(),
                processedUnit.unitStatistics(),
                vehicleTypes,
                rankingUnit.explanation()
        );
    }

    public List<ProcessedUnitModel> toProcessedUnitModelList(List<RankingUnit> processedUnits) {
        return processedUnits.stream()
                .map(ModelMapper::toProcessedUnitModel)
                .collect(Collectors.toList());
    }

    private UnitModel toUnitModel(Unit unit) {
        return new UnitModel(
                unit.getName(), unit.getLocation(), unit.getLatitude(), unit.getLongitude()
        );
    }
}
