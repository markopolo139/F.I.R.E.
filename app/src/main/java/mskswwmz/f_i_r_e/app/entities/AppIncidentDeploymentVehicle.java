package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.businness.entities.Firefighter;
import mskswwmz.f_i_r_e.businness.entities.IncidentDeploymentVehicle;

import java.time.LocalDateTime;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppIncidentDeploymentVehicle extends IncidentDeploymentVehicle {
    Integer id;

    public AppIncidentDeploymentVehicle( Integer id, LocalDateTime departureTime, LocalDateTime arrivalTime, List<Firefighter> firefighters) {
        super(departureTime, arrivalTime, firefighters);
        this.id = id;
    }
}
