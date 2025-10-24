package mskswwmz.f_i_r_e.app.services.repositories;

import mskswwmz.f_i_r_e.app.persistence.entities.IncidentDeployment;

import java.util.List;

public interface IncidentDeploymentRepository {
    List<IncidentDeployment> findByUnitId(Integer unitId);
}
