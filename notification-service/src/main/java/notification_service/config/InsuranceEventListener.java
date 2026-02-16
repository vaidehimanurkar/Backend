package notification_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import notification_service.dto.InsuranceEvent;
import notification_service.models.Notification;
import notification_service.service.NotificationService;

@Component
public class InsuranceEventListener {

private final NotificationService notificationService;

@Value("${app.kafka.topic.insurance:insurance}")
private String insuranceTopic;

public InsuranceEventListener(NotificationService notificationService) {
 this.notificationService = notificationService;
}

@KafkaListener(
   topics = "${app.kafka.topic.insurance:insurance}",
   groupId = "${spring.kafka.consumer.group-id}",
   containerFactory = "insuranceEventKafkaListenerContainerFactory"
)
public void onMessage(InsuranceEvent event) {
 // Map event -> Notification and persist
 Notification n = new Notification();
 n.setUserId(event.getUserId());
 n.setType(event.getType() == null ? "in-app" : event.getType());
 n.setMessage(event.getMessage() == null ? "Notification received" : event.getMessage());
 n.setStatus("SENT");

 notificationService.sendNotification(n);
}
}