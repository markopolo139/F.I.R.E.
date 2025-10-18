package mskswwmz.f_i_r_e.businness.value.utils;

import java.time.LocalTime;

public final class TimeUtils {
    public static boolean isBetween(LocalTime time, LocalTime from, LocalTime to) {
        if (time == from || time == to) return true;

        final boolean isOvernight = to.isBefore(from);

        if (isOvernight) {
            return time.isAfter(from) || time.isBefore(to);
        } else {
            return time.isAfter(from) && time.isBefore(to);
        }
    }
}
