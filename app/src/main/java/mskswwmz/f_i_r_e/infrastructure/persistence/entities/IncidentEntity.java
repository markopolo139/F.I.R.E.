package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.Set;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@Entity
@Table(name = "incident")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
@Getter
public class IncidentEntity extends BaseEntity {
    public IncidentEntity(Integer id, Boolean isFalseAlarm, ProcessedReportEntity processedReport, Set<IncidentDeploymentEntity> deployments) {
        super(id);
        this.isFalseAlarm = isFalseAlarm;
        this.processedReport = processedReport;
        this.deployments = deployments;
    }

    @NotNull
    @Column(name = "is_false_alarm", nullable = false)
    Boolean isFalseAlarm;

    @OneToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "processed_report_id")
    ProcessedReportEntity processedReport;

    @OneToMany(mappedBy = "incident")
    Set<IncidentDeploymentEntity> deployments;

    public void addDeployment(IncidentDeploymentEntity d) {
        deployments.add(d);
        d.setIncident(this);
    }

    public void removeDeployment(IncidentDeploymentEntity d) {
        deployments.remove(d);
        d.setIncident(null);
    }
}