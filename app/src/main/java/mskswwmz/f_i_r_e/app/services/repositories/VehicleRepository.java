package mskswwmz.f_i_r_e.app.services.repositories;

import mskswwmz.f_i_r_e.app.persistence.entities.Vehicle;

import java.util.List;

public interface VehicleRepository {
    List<Vehicle> findByUnitId(Integer unitId);
}
