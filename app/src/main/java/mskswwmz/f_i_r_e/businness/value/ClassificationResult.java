package mskswwmz.f_i_r_e.businness.value;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
public class ClassificationResult {
    boolean isFire;
    boolean isOverSecondFloor;
    Boolean isOverTwoCasualties;
    Boolean isHazmat;
    IncidentLocationCategory incidentLocationCategory;

    public ClassificationResult(boolean isFire, boolean isOverSecondFloor, IncidentLocationCategory incidentLocationCategory) {
        this.isFire = isFire;
        this.isOverSecondFloor = isOverSecondFloor;
        this.incidentLocationCategory = incidentLocationCategory;
    }

    public ClassificationResult(boolean isFire, boolean isOverSecondFloor, Boolean isOverTwoCasualties, Boolean isHazmat) {
        this.isFire = isFire;
        this.isOverSecondFloor = isOverSecondFloor;
        this.isOverTwoCasualties = isOverTwoCasualties;
        this.isHazmat = isHazmat;
    }
}
