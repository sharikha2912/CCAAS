package Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.AuditLog;

@Repository
public interface AuditlogRepo extends JpaRepository<AuditLog,Long> {

}
