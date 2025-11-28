package mskswwmz.f_i_r_e.businness.value;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public enum IncidentLocationCategory {
    A, // Obiekt użyteczności publicznej, obiekt mieszkalny
    B, // Lasy, uprawy, pojazdy
    C, // Obiekt przemysłowy, obiekt magazynowy
}
