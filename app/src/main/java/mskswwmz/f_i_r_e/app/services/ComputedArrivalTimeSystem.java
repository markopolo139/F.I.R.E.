package mskswwmz.f_i_r_e.app.services;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.app.entities.AppUnit;
import mskswwmz.f_i_r_e.app.services.repositories.UnitRepository;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class ComputedArrivalTimeSystem {
    DistanceService distanceService;
    UnitRepository unitRepository;

    public Map<AppUnit, Long> getUnitsWithEstimatedTravelTime(String location) {
        //Use geolocations to calculate straight line distance and then for top 10 use Google Maps api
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
                .map(it -> Map.entry(it, distanceService.getDistanceAndTime(it.getLocation(), location)))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().duration().getSeconds(),
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }
}
