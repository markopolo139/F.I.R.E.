package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.Set;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@Entity
@Table(name = "incident")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
@Getter
public class IncidentEntity extends BaseEntity {
    public IncidentEntity(Integer id, Boolean isFalseAlarm, Set<IncidentDeploymentEntity> deployments) {
        super(id);
        this.isFalseAlarm = isFalseAlarm;
        this.deployments = deployments;
    }

    @NotNull
    @Column(name = "is_false_alarm", nullable = false)
    Boolean isFalseAlarm;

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