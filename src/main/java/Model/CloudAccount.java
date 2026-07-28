package Model;

import Enumeration.CloudProvider;
import Enumeration.ResourceStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="CloudAccount")
@Data
public class CloudAccount {
	
	@Id
	private Long accountId;
	
	@Enumerated(EnumType.STRING)
	private CloudProvider provider;
	private String accountName;
	private String accountNumber;
	private String region;
	private ResourceStatus status;
	
	

}