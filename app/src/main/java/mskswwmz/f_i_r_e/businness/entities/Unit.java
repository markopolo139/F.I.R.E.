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
public class Unit {
    String name;
    String location;
    UnitStatistics statistics;
    List<Firefighter> firefighters;
    List<Vehicle> vehicles;
    List<IncidentDeployment> incidentHistory;
}
