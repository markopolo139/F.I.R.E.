package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.Firefighter;
import mskswwmz.f_i_r_e.businness.entities.IncidentDeploymentVehicle;
import mskswwmz.f_i_r_e.businness.entities.Vehicle;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppIncidentDeploymentVehicle extends IncidentDeploymentVehicle {
    Integer id;

    public AppIncidentDeploymentVehicle(Integer id, Vehicle vehicle, LocalDateTime departureTime, LocalDateTime arrivalTime, List<Firefighter> firefighters) {
        super(vehicle, departureTime, arrivalTime, firefighters);
        this.id = id;
    }
}
