package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import mskswwmz.f_i_r_e.app.services.repositories.FirefighterRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.FirefighterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FirefighterJPARepository extends JpaRepository<FirefighterEntity, Integer>, FirefighterRepository { }
