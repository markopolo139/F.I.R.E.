package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.log4j.Log4j2;
import lombok.val;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.app.entities.AppUnit;
import mskswwmz.f_i_r_e.app.entities.TravelInfo;
import mskswwmz.f_i_r_e.app.exceptions.DistanceServiceException;
import mskswwmz.f_i_r_e.app.services.repositories.UnitRepository;

@Log4j2
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class ComputedArrivalTimeSystem {
    DistanceService distanceService;
    UnitRepository unitRepository;

    public Map<AppUnit, Duration> getUnitsWithEstimatedTravelDurationMap(String location) {
        val geoLocation = distanceService.getLocationCoordinates(location);
        val units = unitRepository.getAllFetchedEagerly();
        return units.stream()
                .filter(it -> it.getLatitude() != null && it.getLongitude() != null)
                .sorted(Comparator.comparing(
                                it -> Math.sqrt(
                                        Math.pow((it.getLatitude() - geoLocation.lat), 2) + Math.pow((it.getLongitude() - geoLocation.lng), 2)
                                )
                        )
                )
                .limit(10)
                .map(it -> {
                    try {
                        return Map.entry(it, distanceService.getDistanceAndTime(it.getLocation(), location));
                    } catch (DistanceServiceException e) {
                        log.warn("Error getting distance and time for unit id {}, giving max possible values to continue.", it.getId(), e.getCause());
                        return Map.entry(
                                it, new TravelInfo(Long.MAX_VALUE, Duration.ofSeconds(Long.MAX_VALUE), "Api error, using max values")
                        );
                    }
                })
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().duration(),
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }
}
