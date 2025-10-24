package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.businness.entities.IncidentDeployment;
import mskswwmz.f_i_r_e.businness.entities.IncidentDeploymentVehicle;

import java.time.LocalDateTime;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppIncidentDeployment extends IncidentDeployment {
    Integer id;

    public AppIncidentDeployment(Integer id, LocalDateTime alertTime, List<IncidentDeploymentVehicle> deployedVehicles) {
        super(alertTime, deployedVehicles);
        this.id = id;
    }
}
