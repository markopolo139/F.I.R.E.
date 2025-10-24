package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import mskswwmz.f_i_r_e.app.services.repositories.IncidentRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.IncidentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentJPARepository extends JpaRepository<IncidentEntity, Integer>, IncidentRepository { }
