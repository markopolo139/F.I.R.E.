package mskswwmz.f_i_r_e.businness.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;

import java.time.LocalDateTime;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class IncidentDeployment {
    @EqualsAndHashCode.Exclude @Setter @NonFinal Incident incident;
    @EqualsAndHashCode.Exclude @Setter @NonFinal Unit unit;
    @With LocalDateTime alertTime;
    @With List<IncidentDeploymentVehicle> deployedVehicles;
}
