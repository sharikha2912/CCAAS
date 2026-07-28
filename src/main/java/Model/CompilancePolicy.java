package Model;


import Enumeration.PolicyCategory;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
@Table(name="compilancePolicy")

public class CompilancePolicy {
  @Id
  
  private Long policyId;
  private String policyName;

  @Enumerated(EnumType.STRING)
	private PolicyCategory category;
  private String version;

}
