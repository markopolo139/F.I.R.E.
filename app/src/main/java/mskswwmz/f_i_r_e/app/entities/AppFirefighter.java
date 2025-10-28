package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.util.Set;

import mskswwmz.f_i_r_e.businness.entities.Firefighter;
import mskswwmz.f_i_r_e.businness.value.TrainingTypes;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppFirefighter extends Firefighter {
    Integer id;

    public AppFirefighter(Integer id, Set<TrainingTypes> trainings) {
        super(trainings);
        this.id = id;
    }
}
