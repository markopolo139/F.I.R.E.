package mskswwmz.f_i_r_e.app.persistence.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.businness.value.IncidentType;
import mskswwmz.f_i_r_e.businness.value.TrainingTypes;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "firefighter")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Firefighter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "unit_id")
    @Setter
    Unit unit;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "firefighter_training_types", joinColumns = @JoinColumn(name = "firefighter_id"))
    @Column(name = "training_type", nullable = false)
    @Enumerated(EnumType.STRING)
    Set<TrainingTypes> trainings;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Firefighter that = (Firefighter) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }
}