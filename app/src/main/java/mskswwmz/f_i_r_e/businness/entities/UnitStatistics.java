package mskswwmz.f_i_r_e.businness.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

import mskswwmz.f_i_r_e.businness.value.TimeSlot;
import mskswwmz.f_i_r_e.businness.config.BusinessProperties;

@FieldDefaults(level = AccessLevel.PROTECTED)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class UnitStatistics {
    @Setter(AccessLevel.PROTECTED) List<UnitStatisticsDispatchEstimation> dispatchEstimations;

    public UnitStatisticsDispatchEstimation getOrDefaultDispatchEstimation(TimeSlot timeSlot) {
        return dispatchEstimations.stream()
                .filter(de -> de.getTimeSlot() == timeSlot)
                .findFirst()
                .orElseGet(() -> {
                    val newDispatchEstimation = new UnitStatisticsDispatchEstimation(timeSlot, BusinessProperties.getDefaultDepartureTimeSeconds());
                    dispatchEstimations.add(newDispatchEstimation);
                    return newDispatchEstimation;
                });
    }

    public void createDispatchEstimation(TimeSlot timeSlot, int estimatedSeconds) {
        UnitStatisticsDispatchEstimation newDispatchEstimation = getOrDefaultDispatchEstimation(timeSlot);
        newDispatchEstimation.setSeconds(estimatedSeconds);
    }
}
