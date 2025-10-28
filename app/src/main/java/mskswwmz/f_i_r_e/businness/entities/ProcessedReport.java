package mskswwmz.f_i_r_e.businness.entities;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.util.List;

import mskswwmz.f_i_r_e.businness.value.CasualtyQuantity;
import mskswwmz.f_i_r_e.businness.value.IncidentType;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class ProcessedReport {
    CasualtyQuantity casualtyQuantityType;
    RawReport rawReport;
    List<IncidentType> incidentTypes;
}
