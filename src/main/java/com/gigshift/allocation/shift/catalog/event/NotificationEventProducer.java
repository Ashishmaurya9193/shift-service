package com.gigshift.allocation.shift.catalog.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
// Change this import:
import com.gigplatform.notification.dto.NotificationEvent;  // Consumer's package!!


@Slf4j
@Component
public class NotificationEventProducer {

    public static final String TOPIC_NOTIFICATIONS = "notifications";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public NotificationEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEmail(String to, String subject, String text, String correlationId) {
        var event = new NotificationEvent("EMAIL", to, subject, text, correlationId);
        send(event);
    }

    public void send(NotificationEvent event) {
        String key = (event.getCorrelationId() != null && !event.getCorrelationId().isBlank())
                ? event.getCorrelationId()
                : event.getTo();

        kafkaTemplate.send(TOPIC_NOTIFICATIONS, key, event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish notification event: {}", event, ex);
                    } else {
                        log.info("Published notification event to topic={}, partition={}, offset={}, key={}",
                                TOPIC_NOTIFICATIONS,
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset(),
                                key);
                    }
                });
    }
}
