package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "incident_deployment", uniqueConstraints = @UniqueConstraint(columnNames = {"incident_id", "unit_id"}))
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class IncidentDeployment extends BaseEntity {
    public IncidentDeployment(Integer id, Incident incident, Unit unit, LocalDateTime alertTime, Set<IncidentDeploymentVehicle> deployedVehicles) {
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
    Incident incident;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "unit_id", nullable = false)
    @Setter
    Unit unit;

    @NotNull
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "alert_time", nullable = false)
    @Setter
    LocalDateTime alertTime;

    @OneToMany(mappedBy = "incidentDeployment")
    Set<IncidentDeploymentVehicle> deployedVehicles;

    public void addDeployedVehicle(IncidentDeploymentVehicle dv) {
        deployedVehicles.add(dv);
        dv.setIncidentDeployment(this);
    }

    public void removeDeployedVehicle(IncidentDeploymentVehicle dv) {
        deployedVehicles.remove(dv);
        dv.setIncidentDeployment(null);
    }
}