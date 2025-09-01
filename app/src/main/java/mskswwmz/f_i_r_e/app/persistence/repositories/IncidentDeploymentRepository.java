package mskswwmz.f_i_r_e.app.persistence.repositories;

import mskswwmz.f_i_r_e.app.persistence.entities.IncidentDeployment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentDeploymentRepository extends JpaRepository<IncidentDeployment, Integer> { }
