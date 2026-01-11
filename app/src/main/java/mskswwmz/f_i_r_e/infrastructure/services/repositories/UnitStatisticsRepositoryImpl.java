package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

import mskswwmz.f_i_r_e.app.entities.AppUnitStatistics;
import mskswwmz.f_i_r_e.app.services.repositories.UnitStatisticsRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.UnitStatisticsJPARepository;

import static java.util.Collections.*;
import static mskswwmz.f_i_r_e.infrastructure.services.repositories.EntityConverter.*;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class UnitStatisticsRepositoryImpl implements UnitStatisticsRepository {
    UnitStatisticsJPARepository unitStatisticsJPARepository;

    @Override
    public AppUnitStatistics getUnitStatistics(int unitId) {
        val unitStatistics = unitStatisticsJPARepository.getByUnit_Id(unitId);
        return unitStatistics == null ? new AppUnitStatistics(null, new ArrayList<>()) : unitStatisticsFromEntity(unitStatistics);
    }
}
