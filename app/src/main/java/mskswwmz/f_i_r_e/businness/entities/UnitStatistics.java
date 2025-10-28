package mskswwmz.f_i_r_e.businness.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

import mskswwmz.f_i_r_e.businness.value.TimeSlot;

@FieldDefaults(level = AccessLevel.PROTECTED)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class UnitStatistics {
    @Setter(AccessLevel.PROTECTED) List<UnitStatisticsDispatchEstimation> dispatchEstimations;

    public UnitStatisticsDispatchEstimation getOrCreateDispatchEstimation(TimeSlot timeSlot) {
        return dispatchEstimations.stream()
                .filter(de -> de.getTimeSlot() == timeSlot)
                .findFirst()
                .orElseGet(() -> {
                    UnitStatisticsDispatchEstimation newDispatchEstimation = new UnitStatisticsDispatchEstimation(timeSlot, 0);
                    dispatchEstimations.add(newDispatchEstimation);
                    return newDispatchEstimation;
                });
    }
}
