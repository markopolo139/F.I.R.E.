package mskswwmz.f_i_r_e.app.services.repositories;

import mskswwmz.f_i_r_e.app.entities.AppUnitStatistics;

public interface UnitStatisticsRepository {
    AppUnitStatistics getAppUnitStatistics(int unitId);
}
