package Service;


	import java.util.List;
	import java.util.Optional;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
	import Model.*;
import Repo.AiChatSessionRepo;

import lombok.RequiredArgsConstructor;

	@Service
	@RequiredArgsConstructor
	public class AiChatSessionSerivce {
		
		
		@Autowired
		private AiChatSessionRepo aiChatSessionRepo;
		
		public List<AiChatSession> getAllAiChatSessions(){
			 return aiChatSessionRepo.findAll();
		}
		
		public Optional<AiChatSession> getAiChatSession(Long id) {
			return aiChatSessionRepo.findById(id);
		}

		public AiChatSession newAiChatSession(AiChatSession aiChatSession) {
			return  aiChatSessionRepo.save(aiChatSession);
		}
		
		public void deleteAiChatSession(Long id) {
			aiChatSessionRepo.deleteById(id);
		}

}
