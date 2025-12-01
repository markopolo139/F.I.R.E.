package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.IncidentDeploymentEntity;

@Repository
public interface IncidentDeploymentJPARepository extends JpaRepository<IncidentDeploymentEntity, Integer> {
    List<IncidentDeploymentEntity> findByUnitId(Integer unitId);

    @Query("SELECT d FROM IncidentDeploymentEntity d " +
            "LEFT JOIN FETCH d.deployedVehicles v " +
            "LEFT JOIN FETCH d.unit u " +
            "LEFT JOIN FETCH v.vehicle vh " +
            "LEFT JOIN FETCH v.firefighters vf " +
            "LEFT JOIN FETCH u.firefighters f " +
            "LEFT JOIN FETCH u.vehicles uv " +
            "LEFT JOIN FETCH u.incidentHistory ih " +
            "LEFT JOIN FETCH d.incident i ")
    List<IncidentDeploymentEntity> findAllWithUnitStatistics();
}
