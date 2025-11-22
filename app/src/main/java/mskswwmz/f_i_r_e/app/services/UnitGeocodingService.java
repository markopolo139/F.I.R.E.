package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import mskswwmz.f_i_r_e.app.services.repositories.UnitRepository;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UnitGeocodingService {

    UnitRepository unitRepository;
    DistanceService distanceService;

    public UnitGeocodingService(UnitRepository unitRepository, DistanceService distanceService) {
        this.unitRepository = unitRepository;
        this.distanceService = distanceService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void geocodeAllUnits() {
        val units = unitRepository.getAllFetchedEagerly();
        units.forEach(unit -> {
            if (unit.getLatitude() == null || unit.getLongitude() == null) {
                try {
                    var coordinates = distanceService.getLocationCoordinates(unit.getLocation());
                    unit.setLatitude(coordinates.lat);
                    unit.setLongitude(coordinates.lng);
                } catch (Exception e) {
                    // TODO: Log the error
                    System.out.println("Error in geocodeAllUnits: " + e.getMessage());
                }
            }
        });
        unitRepository.saveAll(units);
    }
}
