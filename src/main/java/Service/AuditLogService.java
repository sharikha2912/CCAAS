package Service;


	import java.util.List;
	import java.util.Optional;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
	import Model.*;

import Repo.AuditlogRepo;

import lombok.RequiredArgsConstructor;

	@Service
	@RequiredArgsConstructor
	public class AuditLogService {
		
		
		@Autowired
		private AuditlogRepo auditLogRepo;
		
		public List<AuditLog> getAllAuditLog(){
			 return auditLogRepo.findAll();
		}
		
		public Optional<AuditLog> getAuditLog(Long id) {
			return auditLogRepo.findById(id);
		}

		public AuditLog newAiChatSession(AuditLog auditLog) {
			return  auditLogRepo.save(auditLog);
		}
		
		public void deleteAuditLog(Long id) {
			auditLogRepo.deleteById(id);
		}

}