package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.UnitEntity;

@Repository
public interface UnitJPARepository extends JpaRepository<UnitEntity, Integer> {
    @Query("SELECT u FROM UnitEntity u LEFT JOIN FETCH u.statistics LEFT JOIN FETCH u.firefighters LEFT JOIN FETCH u.vehicles " +
            "LEFT JOIN FETCH u.incidentHistory id LEFT JOIN FETCH id.incident i LEFT JOIN FETCH id.deployedVehicles dv " +
            "LEFT JOIN FETCH i.processedReport pr LEFT JOIN FETCH dv.firefighters LEFT JOIN FETCH pr.rawReport")
    List<UnitEntity> getAllFetchEagerly();
}
