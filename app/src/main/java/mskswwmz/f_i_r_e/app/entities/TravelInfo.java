package mskswwmz.f_i_r_e.app.entities;

import java.time.Duration;
import com.google.maps.model.Distance;

public record TravelInfo(Distance distance, Duration duration, String humanReadableDuration) {
    public long getDistanceInMeters() {
        return distance.inMeters;
    }
}