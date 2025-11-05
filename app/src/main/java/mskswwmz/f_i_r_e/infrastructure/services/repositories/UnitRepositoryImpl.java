package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppUnit;
import mskswwmz.f_i_r_e.app.services.repositories.UnitRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.UnitJPARepository;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class UnitRepositoryImpl implements UnitRepository {
    UnitJPARepository unitJPARepository;

    @Override
    public void saveAll(Collection<AppUnit> appUnits) {
        unitJPARepository.saveAll(appUnits.stream().map(EntityConverter::unitToEntity).toList());
    }

    @Override
    public List<AppUnit> getAll() {
        return unitJPARepository.findAll().stream().map(EntityConverter::unitFromEntity).toList();
    }

    @Override
    public List<AppUnit> getAllFetchedEagerly() {
        return unitJPARepository.getAllFetchEagerly().stream().map(EntityConverter::unitFromEntity).toList();
    }

    @Override
    public void save(AppUnit unit) {
        unitJPARepository.save(EntityConverter.unitToEntity(unit));
    }
}
