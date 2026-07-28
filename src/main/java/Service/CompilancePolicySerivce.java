package Service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Model.*;
import Repo.CompilancePolicyRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompilancePolicySerivce {
	
	@Autowired
	
	private CompilancePolicyRepo compilancePolicyRepo;
	
	public List<CompilancePolicy> getAllCompilancePolicy(){
		 return compilancePolicyRepo.findAll();
	}
	
	public Optional<CompilancePolicy> getCompilancePolicy(Long id) {
		return compilancePolicyRepo.findById(id);
	}

	public CompilancePolicy newCompilancePolicy(CompilancePolicy compilancePolicy) {
		return  compilancePolicyRepo.save(compilancePolicy);
	}
	
	public void deleteCompilancePolicy(Long id) {
		compilancePolicyRepo.deleteById(id);
	}
}