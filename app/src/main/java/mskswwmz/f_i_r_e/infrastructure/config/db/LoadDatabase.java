package mskswwmz.f_i_r_e.infrastructure.config.db;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.*;
import mskswwmz.f_i_r_e.infrastructure.services.repositories.EntityConverter;

import static mskswwmz.f_i_r_e.infrastructure.config.db.FirefighterMock.*;
import static mskswwmz.f_i_r_e.infrastructure.config.db.IncidentMock.*;
import static mskswwmz.f_i_r_e.infrastructure.config.db.UnitMock.*;
import static mskswwmz.f_i_r_e.infrastructure.config.db.VehicleMock.*;

@Component
@Profile("inmemory")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LoadDatabase {

    FirefighterJPARepository firefighterRepository;
    IncidentJPARepository incidentRepository;
    UnitJPARepository unitRepository;
    VehicleJPARepository vehicleRepository;

    public LoadDatabase(
            FirefighterJPARepository firefighterRepository, IncidentJPARepository incidentRepository,
            UnitJPARepository unitRepository, VehicleJPARepository vehicleRepository
    ) {
        this.firefighterRepository = firefighterRepository;
        this.incidentRepository = incidentRepository;
        this.unitRepository = unitRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void initDatabase() {
        firefighterRepository.saveAll(getMockedFirefighters().stream().map(EntityConverter::firefighterToEntity).toList());
        vehicleRepository.saveAll(getMockedVehicles().stream().map(EntityConverter::vehicleToEntity).toList());
        incidentRepository.saveAll(getMockedIncidents().stream().map(EntityConverter::incidentToEntity).toList());
        unitRepository.saveAll(getMockedUnitsWithIncidents().stream().map(EntityConverter::unitToEntity).toList());

        System.out.println("--- In-Memory Database Initialized ---");
    }

}
