package mskswwmz.f_i_r_e.app.services.repositories;


import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppIncidentDeployment;

public interface IncidentDeploymentRepository {
    List<AppIncidentDeployment> getByUnitId(Integer unitId);
    List<AppIncidentDeployment> getAllWithUnitStatisticsForCalculatingStatistics();
}
