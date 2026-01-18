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
            "LEFT JOIN FETCH v.vehicle vh ")
    List<IncidentDeploymentEntity> findAllWithUnitStatistics();
}
