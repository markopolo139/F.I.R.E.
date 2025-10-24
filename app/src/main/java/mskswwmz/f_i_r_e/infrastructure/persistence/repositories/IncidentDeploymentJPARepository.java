package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import mskswwmz.f_i_r_e.app.services.repositories.IncidentDeploymentRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.IncidentDeploymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidentDeploymentJPARepository extends JpaRepository<IncidentDeploymentEntity, Integer>, IncidentDeploymentRepository {
    List<IncidentDeploymentEntity> findByUnitId(Integer unitId);

    @Query("SELECT d FROM IncidentDeploymentEntity d " +
            "LEFT JOIN FETCH d.deployedVehicles v " +
            "LEFT JOIN FETCH d.unit u ")
    List<IncidentDeploymentEntity> findAllWithUnitStatistics();
}
