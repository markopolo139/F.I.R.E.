package mskswwmz.f_i_r_e.infrastructure.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;
import mskswwmz.f_i_r_e.businness.value.CasualtyQuantity;
import mskswwmz.f_i_r_e.businness.value.IncidentType;

import java.util.Set;

@Entity
@Table(name = "processed_report")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class ProcessedReportEntity extends BaseEntity {
    public ProcessedReportEntity(Integer id, CasualtyQuantity casualtyQuantityType, RawReportEntity rawReport, Set<IncidentType> incidentTypes) {
        super(id);
        this.casualtyQuantityType = casualtyQuantityType;
        this.rawReport = rawReport;
        this.incidentTypes = incidentTypes;
    }

    @NotNull
    @Column(name = "casualty_quantity_type", nullable = false)
    @Enumerated(EnumType.STRING)
    CasualtyQuantity casualtyQuantityType;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "raw_report_id")
    RawReportEntity rawReport;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "processed_report_incident_types", joinColumns = @JoinColumn(name = "report_id"))
    @Column(name = "incident_type", nullable = false)
    @Enumerated(EnumType.STRING)
    Set<IncidentType> incidentTypes;
}