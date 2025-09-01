package mskswwmz.f_i_r_e.app.persistence.repositories;

import jakarta.annotation.Resource;
import mskswwmz.f_i_r_e.app.persistence.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> { }
