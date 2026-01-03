package mskswwmz.f_i_r_e.app.config.logs;

import lombok.experimental.UtilityClass;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

@UtilityClass
public class LogMarkers {
    public final Marker FRONTEND_PUSH = MarkerFactory.getMarker("FRONTEND_PUSH");
}
