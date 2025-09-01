package mskswwmz.f_i_r_e.app.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "raw_report")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class RawReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    Integer id;

    @NotNull
    @ColumnDefault("current_timestamp()")
    @Column(name = "report_time", nullable = false)
    LocalDateTime reportTime;

    @NotNull
    @Column(name = "location", nullable = false)
    String location;

    @NotNull
    @Column(name = "description", nullable = false)
    String description;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RawReport rawReport = (RawReport) o;
        return Objects.equals(getId(), rawReport.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }
}