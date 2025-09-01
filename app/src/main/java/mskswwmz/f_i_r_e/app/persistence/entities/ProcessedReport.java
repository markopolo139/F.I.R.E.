package mskswwmz.f_i_r_e.app.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.businness.value.CasualtyQuantity;
import mskswwmz.f_i_r_e.businness.value.IncidentType;

import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "processed_report")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class ProcessedReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    Integer id;

    @NotNull
    @Column(name = "casualty_quantity_type", nullable = false)
    @Enumerated(EnumType.STRING)
    CasualtyQuantity casualtyQuantityType;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "raw_report_id")
    RawReport rawReport;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "processed_report_incident_types", joinColumns = @JoinColumn(name = "report_id"))
    @Column(name = "incident_type", nullable = false)
    @Enumerated(EnumType.STRING)
    Set<IncidentType> incidentTypes;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProcessedReport that = (ProcessedReport) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }
}