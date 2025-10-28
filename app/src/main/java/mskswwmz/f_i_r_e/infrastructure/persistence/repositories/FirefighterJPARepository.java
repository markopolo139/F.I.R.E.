package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.FirefighterEntity;

@Repository
public interface FirefighterJPARepository extends JpaRepository<FirefighterEntity, Integer> { }
