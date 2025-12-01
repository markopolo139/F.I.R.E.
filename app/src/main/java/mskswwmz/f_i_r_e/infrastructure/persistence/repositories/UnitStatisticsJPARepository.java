package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.UnitStatisticsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UnitStatisticsJPARepository extends JpaRepository<UnitStatisticsEntity, Integer> {
    @Query("SELECT us FROM UnitStatisticsEntity us LEFT JOIN FETCH us.dispatchEstimations WHERE us.unit.id = :unitId")
    UnitStatisticsEntity getByUnit_Id(@Param("unitId") int unit_ID);
}
