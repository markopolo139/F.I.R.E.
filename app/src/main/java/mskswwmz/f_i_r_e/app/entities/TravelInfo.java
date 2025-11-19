package mskswwmz.f_i_r_e.app.entities;

import java.time.Duration;

public record TravelInfo(long distanceInMeters, Duration duration, String humanReadableDuration) { }