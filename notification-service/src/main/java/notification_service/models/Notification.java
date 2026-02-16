package notification_service.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(name = "user_id", nullable = false)
private Long userId;

@Column(nullable = false)
private String message;

@Column(nullable = false)
private String type;   // e.g., "policy", "payment", "claim", "in-app"

@Column(nullable = false)
private String status; // e.g., "SENT", "PENDING", "READ"
}