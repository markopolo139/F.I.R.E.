package mskswwmz.f_i_r_e.businness.value;

import mskswwmz.f_i_r_e.businness.value.utils.TimeUtils;

import java.time.LocalTime;

public enum TimeSlot {
    DAY(LocalTime.of(7, 0), LocalTime.of(15, 0)),
    EVENING(LocalTime.of(15, 0), LocalTime.of(23, 0)),
    NIGHT(LocalTime.of(23, 0), LocalTime.of(7, 0));

    private final LocalTime start;
    private final LocalTime end;

    TimeSlot(LocalTime start, LocalTime end) {
        this.start = start;
        this.end = end;
    }

    public static TimeSlot fromTime(LocalTime time) {
        for (TimeSlot timeSlot : values()) {
            if (TimeUtils.isBetween(time, timeSlot.start, timeSlot.end)) {
                return timeSlot;
            }
        }
        throw new IllegalStateException("No TimeSlot found for time: " + time);
    }
}

