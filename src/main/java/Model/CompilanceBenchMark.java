package Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="compilanceBenchMark")

public class CompilanceBenchMark {
	@Id
	
	private Long benchMarkId;
	private String industry;
	private Integer averageScore;
	private String bestPractice;
	

}
