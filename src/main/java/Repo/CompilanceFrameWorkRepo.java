package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.CompilanceFrameWork;

@Repository
public interface CompilanceFrameWorkRepo extends JpaRepository<CompilanceFrameWork,Long> {

}
