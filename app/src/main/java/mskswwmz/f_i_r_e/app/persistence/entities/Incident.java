package mskswwmz.f_i_r_e.app.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "incident")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    Integer id;

    @NotNull
    @Column(name = "is_false_alarm", nullable = false)
    Boolean isFalseAlarm;

    @OneToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "processed_report_id")
    ProcessedReport processedReport;

    @OneToMany(mappedBy = "incident")
    Set<IncidentDeployment> deployments;

    public void addDeployedVehicle(IncidentDeployment d) {
        deployments.add(d);
        d.setIncident(this);
    }

    public void removeDeployedVehicle(IncidentDeployment d) {
        deployments.remove(d);
        d.setIncident(null);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Incident incident = (Incident) o;
        return Objects.equals(getId(), incident.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }
}