package mskswwmz.f_i_r_e.businness.entities;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;

import java.util.List;

import static java.util.Collections.emptyList;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class Unit {
    String name;
    String location;
    @NonFinal @Setter protected UnitStatistics statistics;
    List<Firefighter> firefighters;
    List<Vehicle> vehicles;
    List<IncidentDeployment> incidentHistory;

    public void addDeployment(IncidentDeployment d) {
        incidentHistory.add(d);
        d.setUnit(this);
    }

    public void removeDeployment(IncidentDeployment d) {
        incidentHistory.remove(d);
        d.setUnit(null);
    }

    @NotNull
    public UnitStatistics getOrCreateStatistics() {
        if (statistics == null) {
            setStatistics(new UnitStatistics(emptyList()));
        }
        return statistics;
    }
}
