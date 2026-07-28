package Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="CompilanceFrameWork")

public class CompilanceFrameWork {
	@Id
	private Long frameWorkId;
	private String frameWorkName;
	private String version;
	private String description;
	

}
