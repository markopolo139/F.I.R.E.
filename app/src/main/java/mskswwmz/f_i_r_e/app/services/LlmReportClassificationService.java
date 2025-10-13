package mskswwmz.f_i_r_e.app.services;

import mskswwmz.f_i_r_e.app.entities.ClassificationResult;

public interface LlmReportClassificationService {
    ClassificationResult classifyDescription(String description);
}
