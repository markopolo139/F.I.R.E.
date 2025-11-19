package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import mskswwmz.f_i_r_e.app.services.repositories.UnitRepository;

@Log4j2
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
                    unitRepository.save(unit);
                } catch (Exception e) {
                    log.error("Error in geocode unit location: {} (error message: {})", unit.getLocation(), e.getMessage(), e.getCause());
                }
            }
        });
        unitRepository.saveAll(units);
    }
}
