package mskswwmz.f_i_r_e.app.services.repositories;


import mskswwmz.f_i_r_e.app.entities.AppIncidentDeployment;

import java.util.List;

public interface IncidentDeploymentRepository {
    List<AppIncidentDeployment> getByUnitId(Integer unitId);
    List<AppIncidentDeployment> getAllWithUnitStatistics();
}
