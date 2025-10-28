package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.Incident;
import mskswwmz.f_i_r_e.businness.entities.IncidentDeployment;
import mskswwmz.f_i_r_e.businness.entities.IncidentDeploymentVehicle;
import mskswwmz.f_i_r_e.businness.entities.Unit;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppIncidentDeployment extends IncidentDeployment {
    Integer id;

    public AppIncidentDeployment(
            Integer id, Incident incident, Unit unit, LocalDateTime alertTime, List<IncidentDeploymentVehicle> deployedVehicles
    ) {
        super(incident, unit, alertTime, deployedVehicles);
        this.id = id;
    }

    public AppIncidentDeployment(
            Integer id, LocalDateTime alertTime, List<IncidentDeploymentVehicle> deployedVehicles
    ) {
        super(null, null, alertTime, deployedVehicles);
        this.id = id;
    }
}
