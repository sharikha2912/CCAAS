package Model;

import Enumeration.NotificationPriority;
import Enumeration.NotificationStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="Notification")
@Data
public class Notification {
	@Id
	private Long notificationId;
	private String message;
	@Enumerated(EnumType.STRING)
	private NotificationPriority priority;
	private NotificationStatus status;

}
