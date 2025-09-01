package mskswwmz.f_i_r_e.app.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "incident_deployment")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class IncidentDeployment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "incident_id")
    @Setter
    Incident incident;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "unit_id")
    @Setter
    Unit unit;

    @NotNull
    @ColumnDefault("current_timestamp()")
    @Column(name = "alert_time", nullable = false)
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IncidentDeployment that = (IncidentDeployment) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }
}