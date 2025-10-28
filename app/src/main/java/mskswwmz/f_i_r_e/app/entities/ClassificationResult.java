package mskswwmz.f_i_r_e.app.entities;

import java.util.List;

import mskswwmz.f_i_r_e.businness.value.CasualtyQuantity;
import mskswwmz.f_i_r_e.businness.value.IncidentType;

public record ClassificationResult(CasualtyQuantity injuries, List<IncidentType> eventTypes) { }
