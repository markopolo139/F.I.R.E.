package mskswwmz.f_i_r_e.businness.entities;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;

import java.util.ArrayList;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class Unit {
    String name;
    String location;
    @NonFinal @Setter @Nullable Double latitude;
    @NonFinal @Setter @Nullable Double longitude;
    @NonFinal @Setter @Nullable UnitStatistics statistics;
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
            setStatistics(new UnitStatistics(new ArrayList<>()));
        }
        return statistics;
    }
}
