package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.Incident;
import mskswwmz.f_i_r_e.businness.entities.IncidentDeployment;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppIncident extends Incident {
    Integer id;

    public AppIncident(Integer id, Boolean isFalseAlarm, List<IncidentDeployment> deployments) {
        super(isFalseAlarm, deployments);
        this.id = id;
    }
}
