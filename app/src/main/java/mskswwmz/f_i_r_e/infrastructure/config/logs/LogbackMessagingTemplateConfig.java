package mskswwmz.f_i_r_e.infrastructure.config.logs;

import jakarta.annotation.PostConstruct;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.SimpMessagingTemplate;

@Configuration
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class LogbackMessagingTemplateConfig {
    private final SimpMessagingTemplate messagingTemplate;

    @PostConstruct
    public void init() {
        WebSocketJsonAppender.setMessagingTemplate(messagingTemplate);
    }
}
