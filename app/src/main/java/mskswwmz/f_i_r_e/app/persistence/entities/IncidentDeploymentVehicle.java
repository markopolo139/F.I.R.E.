package mskswwmz.f_i_r_e.app.persistence.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "incident_deployment_vehicles")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class IncidentDeploymentVehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "incident_deployment_id")
    @Setter
    IncidentDeployment incidentDeployment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id")
    Vehicle vehicle;

    @Column(name = "departure_time")
    LocalDateTime departureTime;

    @Column(name = "arrival_time")
    LocalDateTime arrivalTime;

    @ManyToMany
    @JoinTable(
            name = "incident_deployment_vehicle_firefighters", joinColumns = @JoinColumn(name = "incident_deployment_vehicle_id"),
            inverseJoinColumns = @JoinColumn(name = "firefighter_id")
    )
    Set<Firefighter> firefighters;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IncidentDeploymentVehicle that = (IncidentDeploymentVehicle) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }
}