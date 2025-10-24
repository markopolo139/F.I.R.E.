package mskswwmz.f_i_r_e.businness.value.utils;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.time.LocalTime;

@UtilityClass
public class TimeUtils {
    public boolean isBetween(LocalTime time, LocalTime from, LocalTime to) {
        if (time == from || time == to) return true;

        val isOvernight = to.isBefore(from);

        if (isOvernight) {
            return time.isAfter(from) || time.isBefore(to);
        } else {
            return time.isAfter(from) && time.isBefore(to);
        }
    }
}
