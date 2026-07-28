package Model;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="AiChatSession")

public class AiChatSession {
	@Id
	
	private Long chatId;
	private String question;
	private Long answer;
	private LocalDateTime Timestamp;
	

}
