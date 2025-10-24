package mskswwmz.f_i_r_e.businness.exceptions;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class InvalidDispatchTimeWindowHoursException extends RuntimeException {

    int invalidValue;

    public InvalidDispatchTimeWindowHoursException(int invalidValue, int minValue, int maxValue) {
        super("Invalid dispatch time window: " + invalidValue +
                ". Value must be between " + minValue + " and " + maxValue + " hours.");
        this.invalidValue = invalidValue;
    }
}