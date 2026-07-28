package Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Model.*;
import Repo.ViolationRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ViolationService {
	
	
	@Autowired
	private ViolationRepo violationRepo;
	
	public List<Violation> getAllViolation(){
		 return violationRepo.findAll();
	}
	
	public Optional<Violation> getViolation(Long id) {
		return violationRepo.findById(id);
	}

	public Violation newUser(Violation violation) {
		return  violationRepo.save(violation);
	}
	
	public void deleteViolation(Long id) {
		violationRepo.deleteById(id);
	}
}