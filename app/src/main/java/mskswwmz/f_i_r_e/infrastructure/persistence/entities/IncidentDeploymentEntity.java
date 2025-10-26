package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.Set;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@Entity
@Table(name = "incident_deployment", uniqueConstraints = @UniqueConstraint(columnNames = {"incident_id", "unit_id"}))
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class IncidentDeploymentEntity extends BaseEntity {
    public IncidentDeploymentEntity(Integer id, IncidentEntity incident, UnitEntity unit, LocalDateTime alertTime, Set<IncidentDeploymentVehicleEntity> deployedVehicles) {
        super(id);
        this.incident = incident;
        this.unit = unit;
        this.alertTime = alertTime;
        this.deployedVehicles = deployedVehicles;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "incident_id", nullable = false)
    @Setter
    @Nullable
    IncidentEntity incident;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "unit_id", nullable = false)
    @Setter
    @Nullable
    UnitEntity unit;

    @NotNull
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "alert_time", nullable = false)
    @Setter
    LocalDateTime alertTime;

    @OneToMany(mappedBy = "incidentDeployment")
    Set<IncidentDeploymentVehicleEntity> deployedVehicles;

    public void addDeployedVehicle(IncidentDeploymentVehicleEntity dv) {
        deployedVehicles.add(dv);
        dv.setIncidentDeployment(this);
    }

    public void removeDeployedVehicle(IncidentDeploymentVehicleEntity dv) {
        deployedVehicles.remove(dv);
        dv.setIncidentDeployment(null);
    }
}