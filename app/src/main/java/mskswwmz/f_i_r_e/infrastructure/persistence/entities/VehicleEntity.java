package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;
import mskswwmz.f_i_r_e.businness.value.VehicleOffroadCapability;
import mskswwmz.f_i_r_e.businness.value.VehicleType;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "vehicle")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class VehicleEntity extends BaseEntity {
    public VehicleEntity(Integer id, UnitEntity unit, VehicleType type, VehicleOffroadCapability offroadCapability) {
        super(id);
        this.unit = unit;
        this.type = type;
        this.offroadCapability = offroadCapability;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "unit_id")
    @Setter
    UnitEntity unit;

    @NotNull
    @Column(name = "type", nullable = false)
    @Enumerated(EnumType.STRING)
    VehicleType type;

    @NotNull
    @Column(name = "offroad_capability", nullable = false)
    @Enumerated(EnumType.STRING)
    VehicleOffroadCapability offroadCapability;
}