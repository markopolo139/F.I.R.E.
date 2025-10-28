package mskswwmz.f_i_r_e.app.entities;

import mskswwmz.f_i_r_e.businness.value.CasualtyQuantity;
import mskswwmz.f_i_r_e.businness.value.IncidentType;

import java.util.List;

public record ClassificationResult(CasualtyQuantity injuries, List<IncidentType> eventTypes) { }
