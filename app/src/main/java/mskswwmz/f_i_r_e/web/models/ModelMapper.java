package mskswwmz.f_i_r_e.web.models;

import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.app.entities.AppRawReport;
import mskswwmz.f_i_r_e.businness.entities.Unit;
import mskswwmz.f_i_r_e.businness.value.ProcessedUnit;
import mskswwmz.f_i_r_e.businness.value.VehicleType;
import mskswwmz.f_i_r_e.web.models.request.RawReportModel;
import mskswwmz.f_i_r_e.web.models.response.ProcessedUnitModel;
import mskswwmz.f_i_r_e.web.models.response.UnitModel;

@UtilityClass
public class ModelMapper {

    public AppRawReport toAppRawReport(RawReportModel model) {
        return new AppRawReport(
                null,
                model.reportTime(),
                model.location(),
                model.description()
        );
    }

    public ProcessedUnitModel toProcessedUnitModel(ProcessedUnit processedUnit) {
        UnitModel unitModel = toUnitModel(processedUnit.unit());
        List<VehicleType> vehicleTypes = processedUnit.vehicleTypesWithVehicleId().values().stream().sorted().toList();

        return new ProcessedUnitModel(
                unitModel,
                processedUnit.estimatedTravelDuration().toSeconds(),
                processedUnit.unitStatistics(),
                vehicleTypes
        );
    }

    public List<ProcessedUnitModel> toProcessedUnitModelList(List<ProcessedUnit> processedUnits) {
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
