package Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.CompilancePolicy;

@Repository
public interface CompilancePolicyRepo extends JpaRepository<CompilancePolicy,Long> {

}

