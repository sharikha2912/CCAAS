package Model;

import Enumeration.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="User")
@Data
public class User {
    @Id
    
    private Long userId;
    private String name;
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;
    private Boolean status;

}