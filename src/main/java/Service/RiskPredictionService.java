package Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Model.*;
import Repo.RiskPredectionRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RiskPredictionService {
	
	
	@Autowired
	private RiskPredectionRepo riskPredictionRepo;
	
	public List<RiskPrediction> getAllRiskPrediction(){
		 return riskPredictionRepo.findAll();
	}
	
	public Optional<RiskPrediction> getRiskPrediction(Long id) {
		return riskPredictionRepo.findById(id);
	}

	public RiskPrediction newv(RiskPrediction riskPrediction) {
		return  riskPredictionRepo.save(riskPrediction);
	}
	
	public void deleteRiskPrediction(Long id) {
		riskPredictionRepo.deleteById(id);
	}
}