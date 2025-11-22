package mskswwmz.f_i_r_e.businness.value;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.extern.log4j.Log4j2;

@Log4j2
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public enum CasualtyQuantity {
    NO_INFO("brak danych"),
    ZERO("0"),
    ONE("1"),
    TWO_THREE("2-3"),
    FOUR_SIX("4-6"),
    SIX_PLUS("6+"),
    MASS("bardzo dużo/katastrofa"),
    ;

    String castString;

    CasualtyQuantity(String castString) {
        this.castString = castString;
    }

    public static CasualtyQuantity fromString(String castString) {
        for (CasualtyQuantity casualtyQuantity : CasualtyQuantity.values()) {
            if (casualtyQuantity.castString.equalsIgnoreCase(castString) || casualtyQuantity.toString().equalsIgnoreCase(castString)) {
                return casualtyQuantity;
            }
        }
        log.error("Invalid casualty quantity provided: {}", castString);
        throw new IllegalArgumentException("Unknown casualty quantity: " + castString);
    }

    @Override
    public String toString() {
        return name().replace("_", " ");
    }
}
