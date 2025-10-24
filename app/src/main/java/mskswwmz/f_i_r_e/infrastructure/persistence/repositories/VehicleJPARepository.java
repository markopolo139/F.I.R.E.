package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    List<Vehicle> findByUnitId(Integer unitId);
}
