package mskswwmz.f_i_r_e.app.persistence.repositories;

import mskswwmz.f_i_r_e.app.persistence.entities.Firefighter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FirefighterRepository extends JpaRepository<Firefighter, Integer> { }
