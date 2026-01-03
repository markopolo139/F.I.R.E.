package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.HashSet;
import java.util.Set;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@Entity
@Table(name = "unit_statistics")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class UnitStatisticsEntity extends BaseEntity {
    public UnitStatisticsEntity(Integer id, UnitEntity unit, Set<UnitStatisticsDispatchEstimationEntity> dispatchEstimations) {
        super(id);
        this.unit = unit;
        this.dispatchEstimations = dispatchEstimations;
    }

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_id", nullable = false, unique = true)
    UnitEntity unit;

    public void setUnit(UnitEntity unit) {
        // Detaching both sides
        if (this.unit != null) {
            this.unit.setStatistics(null);
        }

        this.unit = unit;

        if (unit != null && unit.getStatistics() != this) {
            unit.setStatistics(this);
        }
    }

    @OneToMany(mappedBy = "unitStatistics", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    Set<UnitStatisticsDispatchEstimationEntity> dispatchEstimations = new HashSet<>();

    public void addDispatchEstimation(UnitStatisticsDispatchEstimationEntity usde) {
        dispatchEstimations.add(usde);
        usde.setUnitStatistics(this);
    }
}
