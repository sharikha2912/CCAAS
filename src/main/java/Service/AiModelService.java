package Service;


	import java.util.List;
	import java.util.Optional;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
	import Model.*;

import Repo.AiModelRepo;
import lombok.RequiredArgsConstructor;

	@Service
	@RequiredArgsConstructor
	public class AiModelService {
		
		
		@Autowired
		private AiModelRepo aiModelRepo;
		
		public List<AiModel> getAllAiModel(){
			 return aiModelRepo.findAll();
		}
		
		public Optional<AiModel> getAiModel(Long id) {
			return aiModelRepo.findById(id);
		}

		public AiModel newAiModel(AiModel aiModel) {
			return  aiModelRepo.save(aiModel);
		}
		
		public void deleteAiModel(Long id) {
			aiModelRepo.deleteById(id);
		}

}