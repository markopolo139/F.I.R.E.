package mskswwmz.f_i_r_e.businness.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class IncidentDeploymentVehicle {
    Vehicle vehicle;
    @With LocalDateTime departureTime;
    @With LocalDateTime arrivalTime;
    List<Firefighter> firefighters;
}
