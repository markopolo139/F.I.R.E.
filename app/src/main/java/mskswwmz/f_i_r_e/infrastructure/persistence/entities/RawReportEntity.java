package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;

import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@Entity
@Table(name = "raw_report")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class RawReportEntity extends BaseEntity {
    public RawReportEntity(Integer id, LocalDateTime reportTime, String location, String description) {
        super(id);
        this.reportTime = reportTime;
        this.location = location;
        this.description = description;
    }

    @NotNull
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "report_time", nullable = false)
    LocalDateTime reportTime;

    @NotNull
    @Column(name = "location", nullable = false)
    String location;

    @NotNull
    @Column(name = "description", nullable = false)
    String description;
}