package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.AiChatSession;

@Repository
public interface AiChatSessionRepo extends JpaRepository<AiChatSession,Long>{

}
