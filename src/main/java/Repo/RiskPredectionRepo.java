package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.RiskPrediction;

@Repository
public interface RiskPredectionRepo extends JpaRepository<RiskPrediction,Long> {

}
