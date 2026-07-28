package Model;


import Enumeration.CompilanceStatus;
import Enumeration.RiskLevel;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="SimulationResult")
@Data

public class SimulationResult {
	@Id
	private Long resultId;
	
	@Enumerated(EnumType.STRING)
	private CompilanceStatus complianceStatus;
	private int predictedViolations;
	private RiskLevel riskLevel;
}
