package mskswwmz.f_i_r_e.businness.entities;

import jakarta.annotation.Nullable;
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
    @EqualsAndHashCode.Exclude @Setter @NonFinal @Nullable Incident incident;
    @EqualsAndHashCode.Exclude @Setter @NonFinal @Nullable Unit unit;
    @With LocalDateTime alertTime;
    @With List<IncidentDeploymentVehicle> deployedVehicles;
}
