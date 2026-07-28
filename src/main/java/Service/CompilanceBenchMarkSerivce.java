package Service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Model.*;
import Repo.CompilanceBenchMarkRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompilanceBenchMarkSerivce {
	
	
	@Autowired
	private CompilanceBenchMarkRepo compilanceBenchMarkRepo;
	
	public List<CompilanceBenchMark> getAllCompilanceBenchMark(){
		 return compilanceBenchMarkRepo.findAll();
	}
	
	public Optional<CompilanceBenchMark> getCompilanceBenchMark(Long id) {
		return compilanceBenchMarkRepo.findById(id);
	}

	public CompilanceBenchMark newCompilanceBenchMark(CompilanceBenchMark compilanceBenchMark) {
		return  compilanceBenchMarkRepo.save(compilanceBenchMark);
	}
	
	public void deleteCompilanceBenchMark(Long id) {
		compilanceBenchMarkRepo.deleteById(id);
	}

}
