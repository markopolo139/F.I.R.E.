package mskswwmz.f_i_r_e.app.services;

import com.google.maps.model.LatLng;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ComputedArrivalTimeSystem {
    DistanceService distanceService;
    UnitRepository unitRepository;
    int unitsLimit;

    @Autowired
    public ComputedArrivalTimeSystem(DistanceService distanceService, UnitRepository unitRepository, @Value("${cats.units.limit}") int unitsLimit) {
        this.distanceService = distanceService;
        this.unitRepository = unitRepository;
        this.unitsLimit = unitsLimit;
    }

    public Map<AppUnit, Duration> getUnitsWithEstimatedTravelDurationMap(String location) {
        return getUnitsWithEstimatedTravelDurationMap(location, 0);
    }

    public Map<AppUnit, Duration> getUnitsWithEstimatedTravelDurationMap(String location, int offset) {
        val targetGeoLocation = distanceService.getLocationCoordinates(location);
        val units = unitRepository.getAllFetchedEagerly();
        return units.stream()
                .filter(it -> it.getLatitude() != null && it.getLongitude() != null)
                .sorted(Comparator.comparing(
                                it -> Math.sqrt(
                                        Math.pow((it.getLatitude() - targetGeoLocation.lat), 2) + Math.pow((it.getLongitude() - targetGeoLocation.lng), 2)
                                )
                        )
                )
                .skip(offset)
                .limit(unitsLimit)
                .map(it -> {
                    try {
                        return Map.entry(it, distanceService.getDistanceAndTime(new LatLng(it.getLatitude(), it.getLongitude()), targetGeoLocation));
                    } catch (DistanceServiceException e) {
                        log.warn("Error getting distance and time for unit id {}, giving max possible values to continue.", it.getId(), e);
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
