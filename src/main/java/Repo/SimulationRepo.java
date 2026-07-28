package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.Simulation;
import Model.SimulationResult;

@Repository
public interface SimulationRepo extends JpaRepository<Simulation,Long> {

}
