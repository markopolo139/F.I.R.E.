package mskswwmz.f_i_r_e.businness.value;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.val;

import java.util.ArrayList;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UnitExplanation {
    static String FASTEST_UNIT_TEXT = "Fastest Unit in ranking";
    static String ARRIVAL_TIME_TEMPLATE = "Estimated arrival time: %.2f seconds";
    static String COVERED_VEHICLES_TEMPLATE = "Covered vehicle types: %d";

    List<String> explanations;

    private UnitExplanation(List<String> explanations) {
        this.explanations = explanations;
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
            val explanations = new ArrayList<String>();
            if(first) {
                explanations.add(FASTEST_UNIT_TEXT);
            }

            if(arrivalTime != null) {
                explanations.add(ARRIVAL_TIME_TEMPLATE.formatted(arrivalTime));
            }

            if(!coveredVehicles.isEmpty()) {
                explanations.add(COVERED_VEHICLES_TEMPLATE.formatted(
                        String.join(", ", coveredVehicles.stream().map(Enum::name).toList())
                ));
            }

            return new UnitExplanation(explanations);
        }
    }

    @Override
    public String toString() {
        return String.join("\n", explanations);
    }
}
