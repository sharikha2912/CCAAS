package Service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Model.*;
import Repo.CompilanceScanRepo;
import lombok.RequiredArgsConstructor;

public class CompilanceScanService {
	
	@Autowired
	private CompilanceScanRepo compilanceScanRepo;
	
	public List<CompilanceScan> getAllCompilanceScan(){
		 return compilanceScanRepo.findAll();
	}
	
	public Optional<CompilanceScan> getCompilanceScan(Long id) {
		return compilanceScanRepo.findById(id);
	}

	public CompilanceScan newcompilanceScan(CompilanceScan compilanceScan) {
		return  compilanceScanRepo.save(compilanceScan);
	}
	
	public void deleteCompilanceScan(Long id) {
		compilanceScanRepo.deleteById(id);
	}
}

