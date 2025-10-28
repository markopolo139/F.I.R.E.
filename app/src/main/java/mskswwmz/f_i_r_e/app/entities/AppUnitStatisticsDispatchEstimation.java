package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import mskswwmz.f_i_r_e.businness.entities.UnitStatisticsDispatchEstimation;
import mskswwmz.f_i_r_e.businness.value.TimeSlot;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppUnitStatisticsDispatchEstimation extends UnitStatisticsDispatchEstimation {
    Integer id;

    public AppUnitStatisticsDispatchEstimation(Integer id, TimeSlot timeSlot, Integer seconds) {
        super(timeSlot, seconds);
        this.id = id;
    }

    AppUnitStatisticsDispatchEstimation(TimeSlot timeSlot, Integer seconds) {
        super(timeSlot, seconds);
        this.id = null;
    }
}
