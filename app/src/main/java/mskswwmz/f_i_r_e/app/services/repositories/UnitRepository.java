package mskswwmz.f_i_r_e.app.services.repositories;

import java.util.Collection;
import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppUnit;

public interface UnitRepository {
    void saveAll(Collection<AppUnit> appUnits);
    List<AppUnit> getAll();
    List<AppUnit> getAllFetchedEagerly();
    void save(AppUnit unit);
}
