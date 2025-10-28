package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.util.List;

import mskswwmz.f_i_r_e.businness.entities.ProcessedReport;
import mskswwmz.f_i_r_e.businness.entities.RawReport;
import mskswwmz.f_i_r_e.businness.value.CasualtyQuantity;
import mskswwmz.f_i_r_e.businness.value.IncidentType;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppProcessedReport extends ProcessedReport {
    Integer id;

    public AppProcessedReport(Integer id, CasualtyQuantity casualtyQuantityType, RawReport rawReport, List<IncidentType> incidentTypes) {
        super(casualtyQuantityType, rawReport, incidentTypes);
        this.id = id;
    }
}
