package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "unit")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class UnitEntity extends BaseEntity {
    public UnitEntity(Integer id, String name, String location, UnitStatisticsEntity statistics, Set<FirefighterEntity> firefighters, Set<VehicleEntity> vehicles, Set<IncidentDeploymentEntity> incidentHistory) {
        super(id);
        this.name = name;
        this.location = location;
        this.statistics = statistics;
        this.firefighters = firefighters;
        this.vehicles = vehicles;
        this.incidentHistory = incidentHistory;
    }

    public UnitEntity(Integer id, String name, String location) {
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
    UnitStatisticsEntity statistics;

    public void setStatistics(UnitStatisticsEntity unitStatistics) {
        // Detaching both sides
        if (statistics != null) {
            statistics.setUnit(null);
        }

        statistics = unitStatistics;

        if (unitStatistics != null && unitStatistics.getUnit() != this) {
            unitStatistics.setUnit(this);
        }
    }

    @NotNull
    public UnitStatisticsEntity getOrCreateStatistics() {
        if (statistics == null) {
            setStatistics(new UnitStatisticsEntity());
        }
        return statistics;
    }

    @OneToMany(mappedBy = "unit")
    Set<FirefighterEntity> firefighters = new HashSet<>();

    @OneToMany(mappedBy = "unit")
    Set<VehicleEntity> vehicles = new HashSet<>();

    @OneToMany(mappedBy = "unit")
    Set<IncidentDeploymentEntity> incidentHistory = new HashSet<>();

    public void addFirefighter(FirefighterEntity f) {
        firefighters.add(f);
        f.setUnit(this);
    }

    public void removeFirefighter(FirefighterEntity f) {
        firefighters.remove(f);
        f.setUnit(null);
    }

    public void addVehicle(VehicleEntity v) {
        vehicles.add(v);
        v.setUnit(this);
    }

    public void removeVehicle(VehicleEntity v) {
        vehicles.remove(v);
        v.setUnit(null);
    }

    public void addIncidentDeployment(IncidentDeploymentEntity i) {
        incidentHistory.add(i);
        i.setUnit(this);
    }

    public void removeIncidentDeployment(IncidentDeploymentEntity i) {
        incidentHistory.remove(i);
        i.setUnit(null);
    }
}