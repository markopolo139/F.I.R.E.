package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.businness.entities.UnitStatistics;
import mskswwmz.f_i_r_e.businness.entities.UnitStatisticsDispatchEstimation;

import java.util.List;
import java.util.stream.Collectors;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppUnitStatistics extends UnitStatistics {
    Integer id;

    public AppUnitStatistics(Integer id, List<UnitStatisticsDispatchEstimation> dispatchEstimations) {
        super(dispatchEstimations);
        this.id = id;
    }

    AppUnitStatistics(List<UnitStatisticsDispatchEstimation> dispatchEstimations) {
        super(dispatchEstimations);
        this.id = null;
    }

    public void mapUnitStatisticsDispatchEstimationsToApp() {
         setDispatchEstimations(dispatchEstimations.stream()
                 .map(
                         it -> !(it instanceof AppUnitStatisticsDispatchEstimation)
                                 ? new AppUnitStatisticsDispatchEstimation(it.getTimeSlot(), it.getSeconds())
                                 : it
                 ).collect(Collectors.toList())
         );
    }
}
