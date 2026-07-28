package Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Model.*;
import Repo.CompilanceRuleRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompilanceRuleService {
	
	@Autowired
	private CompilanceRuleRepo compilanceRuleRepo;
	
	public List<CompilanceRule> getAllCompilanceRule(){
		 return compilanceRuleRepo.findAll();
	}
	
	public Optional<CompilanceRule> getCompilanceRule(Long id) {
		return compilanceRuleRepo.findById(id);
	}

	public CompilanceRule newCompilanceRule(CompilanceRule compilanceRule) {
		return  compilanceRuleRepo.save(compilanceRule);
	}
	
	public void deleteCompilanceRule(Long id) {
		compilanceRuleRepo.deleteById(id);
	
}
	
}
