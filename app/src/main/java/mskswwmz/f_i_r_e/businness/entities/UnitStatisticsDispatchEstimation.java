package mskswwmz.f_i_r_e.businness.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;

import mskswwmz.f_i_r_e.businness.value.TimeSlot;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class UnitStatisticsDispatchEstimation {
    TimeSlot timeSlot;
    @Setter @NonFinal Integer seconds;
}
