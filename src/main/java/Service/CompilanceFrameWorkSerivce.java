package Service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Model.*;
import Repo.CompilanceFrameWorkRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompilanceFrameWorkSerivce {
	
	
	@Autowired
	private CompilanceFrameWorkRepo compilanceFrameWorkRepo;
	
	public List<CompilanceFrameWork> getAllCompilanceFrameWork(){
		 return compilanceFrameWorkRepo.findAll();
	}
	
	public Optional<CompilanceFrameWork> getCompilanceFrameWork(Long id) {
		return compilanceFrameWorkRepo.findById(id);
	}

	public CompilanceFrameWork newCompilanceFrameWork(CompilanceFrameWork compilanceFrameWork) {
		return  compilanceFrameWorkRepo.save(compilanceFrameWork);
	}
	
	public void deleteCompilanceFrameWork(Long id) {
		compilanceFrameWorkRepo.deleteById(id);
	}
}