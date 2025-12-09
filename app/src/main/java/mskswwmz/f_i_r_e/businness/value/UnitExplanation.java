package mskswwmz.f_i_r_e.businness.value;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UnitExplanation {
    boolean first;
    Long arrivalTime;
    List<VehicleType> coveredVehicles;

    private UnitExplanation(boolean first, Long arrivalTime, List<VehicleType> coveredVehicles) {
        this.first = first;
        this.arrivalTime = arrivalTime;
        this.coveredVehicles = coveredVehicles;
    }

    public static Builder builder() {
        return new Builder();
    }

    @FieldDefaults(level = AccessLevel.PRIVATE)
    public static class Builder{
        boolean first = false;
        Long arrivalTime = null;
        List<VehicleType> coveredVehicles = new ArrayList<>();

        public Builder isFirst(boolean first) {
            this.first = first;
            return this;
        }

        public Builder arrivalTime(Long arrivalTime) {
            this.arrivalTime = arrivalTime;
            return this;
        }

        public Builder coveredVehicles(List<VehicleType> coveredVehicles) {
            this.coveredVehicles = coveredVehicles;
            return this;
        }

        public UnitExplanation build() {
            assert arrivalTime != null;
            return new UnitExplanation(first, arrivalTime, coveredVehicles);
        }
    }
}
