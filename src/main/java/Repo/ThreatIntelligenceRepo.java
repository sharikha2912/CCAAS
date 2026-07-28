package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.ThreatIntelligence;

@Repository
public interface ThreatIntelligenceRepo extends JpaRepository<ThreatIntelligence,Long> {

}
