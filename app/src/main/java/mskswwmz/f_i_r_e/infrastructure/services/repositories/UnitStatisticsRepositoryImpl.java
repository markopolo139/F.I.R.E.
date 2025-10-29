package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

import mskswwmz.f_i_r_e.app.entities.AppUnitStatistics;
import mskswwmz.f_i_r_e.app.services.repositories.UnitStatisticsRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.UnitStatisticsJPARepository;

import static mskswwmz.f_i_r_e.infrastructure.services.repositories.EntityConverter.*;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class UnitStatisticsRepositoryImpl implements UnitStatisticsRepository {
    UnitStatisticsJPARepository unitStatisticsJPARepository;

    @Override
    public AppUnitStatistics getAppUnitStatistics(int unitId) {
        return unitStatisticsFromEntity(unitStatisticsJPARepository.getByUnit_Id(unitId));
    }
}
