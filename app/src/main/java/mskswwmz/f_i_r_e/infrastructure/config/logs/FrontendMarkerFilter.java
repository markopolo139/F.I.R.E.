package mskswwmz.f_i_r_e.infrastructure.config.logs;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.spi.FilterReply;

import static mskswwmz.f_i_r_e.app.config.logs.LogMarkers.*;

public class FrontendMarkerFilter extends Filter<ILoggingEvent> {
    @Override
    public FilterReply decide(ILoggingEvent event) {
        if (event.getMarkerList() == null) {
            return FilterReply.DENY;
        }

        boolean hasMarker = event.getMarkerList().stream().anyMatch(m -> m.contains(FRONTEND_PUSH));

        return hasMarker ? FilterReply.ACCEPT : FilterReply.DENY;
    }
}
