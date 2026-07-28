package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.AiModel;

@Repository
public interface AiModelRepo extends JpaRepository<AiModel,Long>{

}
