package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Component;

import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppVehicle;
import mskswwmz.f_i_r_e.app.services.repositories.VehicleRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.VehicleJPARepository;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class VehicleRepositoryImpl implements VehicleRepository {
    VehicleJPARepository vehicleJPARepository;

    @Override
    public List<AppVehicle> getByUnitId(Integer unitId) {
        val vehicles = vehicleJPARepository.findByUnitId(unitId);
        return vehicles.stream().map(EntityConverter::vehicleFromEntity).toList();
    }
}
