package mskswwmz.f_i_r_e.businness.entities;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class Incident {
    Boolean isFalseAlarm;
    ProcessedReport processedReport;
    List<IncidentDeployment> deployments;

    public void addDeployment(IncidentDeployment d) {
        deployments.add(d);
        d.setIncident(this);
    }

    public void removeDeployment(IncidentDeployment d) {
        deployments.remove(d);
        d.setIncident(null);
    }
}
