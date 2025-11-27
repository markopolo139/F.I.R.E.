package mskswwmz.f_i_r_e.app.services;


import mskswwmz.f_i_r_e.businness.value.ClassificationResult;

public interface LlmReportClassificationService {
    ClassificationResult classifyDescription(String description);
}
