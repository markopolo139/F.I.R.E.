package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.businness.value.ClassificationResult;
import mskswwmz.f_i_r_e.businness.value.IncidentLocationCategory;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

import java.util.ArrayList;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class ReportClassificationToVehicleTypesMapper {
    /*
    In case of mapping classification results to vehicle types and then looking for corresponding vehicles
    in the considered units, one should remember that VehicleType.GBA corresponds to the general type of GBA but also
    includes its derivatives like GBARt.
    When the result of the mapping includes VehicleType.SD one should also look for VehicleType.SH or VehicleType.SCH
     */
    public List<VehicleType> mapReportClassificationToVehicleTypes(ClassificationResult classificationResult) {
        List<VehicleType> vehicleTypes = new ArrayList<>();
        vehicleTypes.add(VehicleType.GBA);

        if (classificationResult.isFire()) {
            vehicleTypes.add(VehicleType.GCBA);

            if (classificationResult.getIncidentLocationCategory() == IncidentLocationCategory.B) {
                vehicleTypes.add(VehicleType.GCBA);
            }

            if (classificationResult.isOverSecondFloor()) {
                vehicleTypes.add(VehicleType.GBA);
                vehicleTypes.add(VehicleType.SD);
            }
        } else {
            if (classificationResult.getIsOverTwoCasualties()) {
                vehicleTypes.add(VehicleType.GBA);
            }

            if (classificationResult.isOverSecondFloor()) {
                vehicleTypes.add(VehicleType.SD);
            }

            if (classificationResult.getIsHazmat()) {
                vehicleTypes.add(VehicleType.GCBA);
            }
        }

        return vehicleTypes;
    }
}
