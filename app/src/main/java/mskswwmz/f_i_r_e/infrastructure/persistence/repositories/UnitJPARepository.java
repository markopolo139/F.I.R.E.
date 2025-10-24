package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

import mskswwmz.f_i_r_e.app.entities.AppUnit;
import mskswwmz.f_i_r_e.app.services.repositories.UnitRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.UnitEntity;

@Repository
public interface UnitJPARepository extends JpaRepository<UnitEntity, Integer>, UnitRepository {
    default void saveAll(Collection<AppUnit> appUnits) {
        saveAll(appUnits.stream().map(EntityConverter::unitToEntity).toList());
    }
}
