package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.UnitStatisticsEntity;

@Repository
public interface UnitStatisticsJPARepository extends JpaRepository<UnitStatisticsEntity, Integer> {
    UnitStatisticsEntity getByUnit_Id(int unit_ID);
}
