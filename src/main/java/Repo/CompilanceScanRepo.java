package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.CompilanceScan;

@Repository
public interface CompilanceScanRepo extends JpaRepository<CompilanceScan,Long>{

}
