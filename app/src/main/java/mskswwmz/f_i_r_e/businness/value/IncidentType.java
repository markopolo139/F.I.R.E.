package mskswwmz.f_i_r_e.businness.value;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.extern.log4j.Log4j2;

@Log4j2
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public enum IncidentType {
    STRUCTURE_FIRE("pożar budynku"),
    WILDLAND_FIRE("pożar zewnętrzny (las, trawy, na drodze)"),
    TRAFFIC_ACCIDENT("wypadek samochodowy/komunikacyjny"),
    MEDICAL("ratownictwo medyczne"),
    WATER_ICE("ratownictwo wodne/lodowe"),
    HIGH_ALTITUDE("ratownictwo wysokościowe"),
    HAZMAT("ratownictwo hazmat"),
    SEARCH_RESCUE("działania poszukiwawcze"),
    WINDFALL("wiatrołomy (zdarzenia związane z wiatrem)"),
    FLOOD("powódź/podtopienia"),
    ;

    String castString;

    IncidentType(String castString) {
        this.castString = castString;
    }

    public static IncidentType fromString(String castString) {
        for (IncidentType incidentType : IncidentType.values()) {
            if (incidentType.castString.equalsIgnoreCase(castString) || incidentType.toString().equalsIgnoreCase(castString)) {
                return incidentType;
            }
        }
        log.error("Invalid incident type provided: {}", castString);
        throw new IllegalArgumentException("Unknown incident type: " + castString);
    }

    @Override
    public String toString() {
        return name().replace("_", " ");
    }
}
