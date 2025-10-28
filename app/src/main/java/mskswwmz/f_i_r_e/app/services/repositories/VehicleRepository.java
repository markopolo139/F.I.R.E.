package mskswwmz.f_i_r_e.app.services.repositories;

import mskswwmz.f_i_r_e.app.entities.AppVehicle;

import java.util.List;

public interface VehicleRepository {
    List<AppVehicle> getByUnitId(Integer unitId);
}
