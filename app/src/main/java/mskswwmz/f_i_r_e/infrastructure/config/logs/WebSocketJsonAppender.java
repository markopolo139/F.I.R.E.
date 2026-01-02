package mskswwmz.f_i_r_e.infrastructure.config.logs;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.UnsynchronizedAppenderBase;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import net.logstash.logback.encoder.LogstashEncoder;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.nio.charset.StandardCharsets;

@FieldDefaults(level = AccessLevel.PRIVATE)
public class WebSocketJsonAppender extends UnsynchronizedAppenderBase<ILoggingEvent> {
    static SimpMessagingTemplate simpMessagingTemplate;
    final LogstashEncoder encoder = new LogstashEncoder();

    public WebSocketJsonAppender() {
        this.encoder.start();
    }

    public static void setMessagingTemplate(SimpMessagingTemplate template) {
        simpMessagingTemplate = template;
    }

    @Override
    protected void append(ILoggingEvent event) {
        if (simpMessagingTemplate == null || !isStarted()) {
            return;
        }

        try {
            byte[] jsonData = encoder.encode(event);
            String jsonString = new String(jsonData, StandardCharsets.UTF_8);

            simpMessagingTemplate.convertAndSend("/topic/recommender-logs", jsonString);

        } catch (Exception e) {
            addError("Failed to push log to websocket", e);
        }
    }

    @Override
    public void stop() {
        super.stop();
        encoder.stop();
    }
}
