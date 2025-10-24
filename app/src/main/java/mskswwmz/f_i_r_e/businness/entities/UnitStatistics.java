package mskswwmz.f_i_r_e.businness.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@FieldDefaults(level = AccessLevel.PROTECTED)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class UnitStatistics {
    @Setter(AccessLevel.PROTECTED) List<UnitStatisticsDispatchEstimation> dispatchEstimations;
}
