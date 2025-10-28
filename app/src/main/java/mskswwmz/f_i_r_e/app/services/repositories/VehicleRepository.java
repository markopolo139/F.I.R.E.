package mskswwmz.f_i_r_e.app.services.repositories;

import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppVehicle;

public interface VehicleRepository {
    List<AppVehicle> getByUnitId(Integer unitId);
}
