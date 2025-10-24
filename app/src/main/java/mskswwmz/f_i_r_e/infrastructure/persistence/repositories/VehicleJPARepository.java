package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import lombok.val;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppVehicle;
import mskswwmz.f_i_r_e.app.services.repositories.VehicleRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.VehicleEntity;

@Repository
public interface VehicleJPARepository extends JpaRepository<VehicleEntity, Integer>, VehicleRepository {
    List<VehicleEntity> findByUnitId(Integer unitId);

    default List<AppVehicle> getByUnitId(Integer unitId) {
        val vehicles = findByUnitId(unitId);
        return vehicles.stream().map(EntityConverter::vehicleFromEntity).toList();
    }
}
