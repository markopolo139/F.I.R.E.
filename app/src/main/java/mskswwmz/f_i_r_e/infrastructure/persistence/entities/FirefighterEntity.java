package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.Set;

import mskswwmz.f_i_r_e.businness.value.TrainingTypes;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@Entity
@Table(name = "firefighter")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class FirefighterEntity extends BaseEntity {
    public FirefighterEntity(Integer id, UnitEntity unit, Set<TrainingTypes> trainings) {
        super(id);
        this.unit = unit;
        this.trainings = trainings;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "unit_id")
    @Setter
    UnitEntity unit;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "firefighter_training_types", joinColumns = @JoinColumn(name = "firefighter_id"))
    @Column(name = "training_type", nullable = false)
    @Enumerated(EnumType.STRING)
    Set<TrainingTypes> trainings;
}