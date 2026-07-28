package Service;


	import java.util.List;
	import java.util.Optional;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
	import Model.*;
import Repo.CloudResourceRepo;
import lombok.RequiredArgsConstructor;

	@Service
	@RequiredArgsConstructor
	public class CloudResourceService {
		
		
		@Autowired
		private CloudResourceRepo cloudResourceRepo;
		
		public List<CloudResource> getAllCloudResource(){
			 return cloudResourceRepo.findAll();
		}
		
		public Optional<CloudResource> getCloudResource(Long id) {
			return cloudResourceRepo.findById(id);
		}

		public CloudResource newCloudResource(CloudResource cloudResource) {
			return  cloudResourceRepo.save(cloudResource);
		}
		
		public void deleteCloudResource(Long id) {
			cloudResourceRepo.deleteById(id);
		}

}