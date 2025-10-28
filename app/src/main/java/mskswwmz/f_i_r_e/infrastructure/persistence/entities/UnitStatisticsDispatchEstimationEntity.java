package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import mskswwmz.f_i_r_e.businness.value.TimeSlot;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@Entity
@Table(
    name = "unit_statistics_dispatch_estimation",
    uniqueConstraints = @UniqueConstraint(
            columnNames = {"unit_statistics_id", "time_slot"}
    )
)
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class UnitStatisticsDispatchEstimationEntity extends BaseEntity {
    public UnitStatisticsDispatchEstimationEntity(Integer id, UnitStatisticsEntity unitStatistics, TimeSlot timeSlot, Integer seconds) {
        super(id);
        this.unitStatistics = unitStatistics;
        this.timeSlot = timeSlot;
        this.seconds = seconds;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_statistics_id", nullable = false)
    @Setter
    UnitStatisticsEntity unitStatistics;

    @Enumerated(value = EnumType.STRING)
    @Column(name = "time_slot", nullable = false)
    @Setter
    TimeSlot timeSlot;

    @Column(name = "seconds")
    @Setter
    Integer seconds;
}
