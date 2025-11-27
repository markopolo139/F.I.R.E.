package mskswwmz.f_i_r_e.businness.entities;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import mskswwmz.f_i_r_e.businness.value.ClassificationResult;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class ProcessedReport {
    RawReport rawReport;
    ClassificationResult classificationResult;
}
