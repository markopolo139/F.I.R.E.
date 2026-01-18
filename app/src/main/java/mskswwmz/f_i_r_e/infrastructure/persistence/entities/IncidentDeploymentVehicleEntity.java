package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.Set;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@Entity
@Table(name = "incident_deployment_vehicles")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class IncidentDeploymentVehicleEntity extends BaseEntity {
    public IncidentDeploymentVehicleEntity(Integer id, IncidentDeploymentEntity incidentDeployment, VehicleEntity vehicle, LocalDateTime departureTime, LocalDateTime arrivalTime, Set<FirefighterEntity> firefighters) {
        super(id);
        this.incidentDeployment = incidentDeployment;
        this.vehicle = vehicle;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.firefighters = firefighters;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "incident_deployment_id")
    @Setter
    IncidentDeploymentEntity incidentDeployment;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "vehicle_id")
    VehicleEntity vehicle;

    @Column(name = "departure_time")
    @Setter
    LocalDateTime departureTime;

    @Column(name = "arrival_time")
    LocalDateTime arrivalTime;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "incident_deployment_vehicle_firefighters", joinColumns = @JoinColumn(name = "incident_deployment_vehicle_id"),
            inverseJoinColumns = @JoinColumn(name = "firefighter_id")
    )
    Set<FirefighterEntity> firefighters;
}