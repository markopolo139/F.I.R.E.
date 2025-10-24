package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import mskswwmz.f_i_r_e.app.services.repositories.IncidentDeploymentVehicleRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.IncidentDeploymentVehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentDeploymentVehicleJPARepository extends JpaRepository<IncidentDeploymentVehicleEntity, Integer>, IncidentDeploymentVehicleRepository { }
