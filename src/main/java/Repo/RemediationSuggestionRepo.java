package Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.RemediationSuggestion;
@Repository
public interface RemediationSuggestionRepo extends JpaRepository <RemediationSuggestion,Long> {
	
}