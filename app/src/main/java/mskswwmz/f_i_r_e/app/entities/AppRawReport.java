package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

import mskswwmz.f_i_r_e.businness.entities.RawReport;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppRawReport extends RawReport {
    Integer id;

    public AppRawReport(Integer id, LocalDateTime reportTime, String location, String description) {
        super(reportTime, location, description);
        this.id = id;
    }
}
