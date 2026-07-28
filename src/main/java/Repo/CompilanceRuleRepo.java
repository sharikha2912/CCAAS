package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.CompilanceRule;

@Repository
public interface CompilanceRuleRepo extends JpaRepository<CompilanceRule, Long>{

}
