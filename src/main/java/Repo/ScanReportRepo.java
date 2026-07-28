package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.ScanReport;

@Repository
public interface ScanReportRepo extends JpaRepository<ScanReport,Long> {

}
