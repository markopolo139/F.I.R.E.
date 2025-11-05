package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.*;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppUnit extends Unit {
    Integer id;

    public AppUnit(
            Integer id, String name, String location, Double latitude, Double longitude, UnitStatistics statistics, List<Firefighter> firefighters,
            List<Vehicle> vehicles, List<IncidentDeployment> incidentHistory
    ) {
        super(name, location, latitude, longitude, statistics, firefighters, vehicles, incidentHistory);
        this.id = id;
    }

    public AppUnit(
            Integer id, String name, String location, Double latitude, Double longitude, List<Firefighter> firefighters,
            List<Vehicle> vehicles, List<IncidentDeployment> incidentHistory
    ) {
        super(name, location, latitude, longitude, null, firefighters, vehicles, incidentHistory);
        this.id = id;
    }

    public void mapUnitStatisticsToApp() {
        if (getStatistics() == null)
            return;

        if (!(getStatistics() instanceof AppUnitStatistics)) {
            setStatistics(new AppUnitStatistics(getStatistics().getDispatchEstimations()));
        }
        ((AppUnitStatistics) (getStatistics())).mapUnitStatisticsDispatchEstimationsToApp();
    }
}
