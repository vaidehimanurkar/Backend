package notification_service.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import notification_service.models.Notification;
import notification_service.repositories.NotificationRepository;

@Service
public class NotificationService {

private final NotificationRepository notificationRepository;

public NotificationService(NotificationRepository notificationRepository) {
 this.notificationRepository = notificationRepository;
}

@Transactional
public Notification sendNotification(Notification notification) {
 // Simple behavior: mark as SENT and save
 notification.setStatus("SENT");
 return notificationRepository.save(notification);
}

@Transactional(readOnly = true)
public List<Notification> getNotificationsByUser(Long userId) {
 return notificationRepository.findByUserId(userId);
}

@Transactional(readOnly = true)
public List<Notification> getAllNotifications() {
 return notificationRepository.findAll();
}
}