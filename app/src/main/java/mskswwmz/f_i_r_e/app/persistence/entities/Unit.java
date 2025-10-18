package mskswwmz.f_i_r_e.app.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.app.persistence.entities.base.BaseEntity;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "unit")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Unit extends BaseEntity {
    public Unit(Integer id, String name, String location, UnitStatistics statistics, Set<Firefighter> firefighters, Set<Vehicle> vehicles, Set<IncidentDeployment> incidentHistory) {
        super(id);
        this.name = name;
        this.location = location;
        this.statistics = statistics;
        this.firefighters = firefighters;
        this.vehicles = vehicles;
        this.incidentHistory = incidentHistory;
    }

    public Unit(Integer id, String name, String location) {
        super(id);
        this.name = name;
        this.location = location;
    }

    @NotNull
    @Column(name = "name", nullable = false)
    String name;

    @NotNull
    @Column(name = "location", nullable = false)
    String location;

    @OneToOne(mappedBy = "unit", cascade = CascadeType.ALL, orphanRemoval = true)
    UnitStatistics statistics;

    public void setStatistics(UnitStatistics unitStatistics) {
        // Detaching both sides
        if (this.statistics != null) {
            this.statistics.setUnit(null);
        }

        this.statistics = unitStatistics;

        if (unitStatistics != null && unitStatistics.getUnit() != this) {
            unitStatistics.setUnit(this);
        }
    }

    @NotNull
    public UnitStatistics getOrCreateStatistics() {
        if (this.statistics == null) {
            this.setStatistics(new UnitStatistics());
        }
        return this.statistics;
    }

    @OneToMany(mappedBy = "unit")
    Set<Firefighter> firefighters = new HashSet<>();

    @OneToMany(mappedBy = "unit")
    Set<Vehicle> vehicles = new HashSet<>();

    @OneToMany(mappedBy = "unit")
    Set<IncidentDeployment> incidentHistory = new HashSet<>();

    public void addFirefighter(Firefighter f) {
        firefighters.add(f);
        f.setUnit(this);
    }

    public void removeFirefighter(Firefighter f) {
        firefighters.remove(f);
        f.setUnit(null);
    }

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
        v.setUnit(this);
    }

    public void removeVehicle(Vehicle v) {
        vehicles.remove(v);
        v.setUnit(null);
    }

    public void addIncidentDeployment(IncidentDeployment i) {
        incidentHistory.add(i);
        i.setUnit(this);
    }

    public void removeIncidentDeployment(IncidentDeployment i) {
        incidentHistory.remove(i);
        i.setUnit(null);
    }
}