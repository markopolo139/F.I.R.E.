package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.IncidentDeployment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidentDeploymentRepository extends JpaRepository<IncidentDeployment, Integer> {
    List<IncidentDeployment> findByUnitId(Integer unitId);

    @Query("SELECT d FROM IncidentDeployment d " +
            "LEFT JOIN FETCH d.deployedVehicles v " +
            "LEFT JOIN FETCH d.unit u ")
    List<IncidentDeployment> findAllWithUnitStatistics();
}
