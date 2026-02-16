package notification_service.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import notification_service.models.Notification;
import notification_service.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

private final NotificationService notificationService;

public NotificationController(NotificationService notificationService) {
 this.notificationService = notificationService;
}

// POST /api/notifications/send
@PostMapping("/send")
public ResponseEntity<Notification> sendNotification(@RequestBody Notification notification) {
 Notification sent = notificationService.sendNotification(notification);
 return new ResponseEntity<>(sent, HttpStatus.CREATED);
}

// GET /api/notifications/user/{userId}
@GetMapping("/user/{userId}")
public ResponseEntity<List<Notification>> getNotificationsByUser(@PathVariable Long userId) {
 return ResponseEntity.ok(notificationService.getNotificationsByUser(userId));
}

// GET /api/notifications
@GetMapping
public ResponseEntity<List<Notification>> getAllNotifications() {
 return ResponseEntity.ok(notificationService.getAllNotifications());
}
}