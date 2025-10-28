package mskswwmz.f_i_r_e.app.services.repositories;

import mskswwmz.f_i_r_e.app.entities.AppUnit;

import java.util.Collection;

public interface UnitRepository {
    void saveAll(Collection<AppUnit> appUnits);
}
