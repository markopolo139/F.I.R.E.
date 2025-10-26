package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

import mskswwmz.f_i_r_e.app.services.repositories.FirefighterRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.FirefighterJPARepository;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
@Component
public class FirefighterRepositoryImpl implements FirefighterRepository {
    FirefighterJPARepository firefighterJPARepository;
}
