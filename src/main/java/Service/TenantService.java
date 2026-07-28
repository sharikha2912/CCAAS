package Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Model.*;
import Repo.TenantRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TenantService {
	
	
	@Autowired
	private TenantRepo tenantRepo;
	
	public List<Tenant> getAllTenant(){
		 return tenantRepo.findAll();
	}
	
	public Optional<Tenant> getTenant(Long id) {
		return tenantRepo.findById(id);
	}

	public Tenant newTenant(Tenant tenant) {
		return  tenantRepo.save(tenant);
	}
	
	public void deleteTenant(Long id) {
		tenantRepo.deleteById(id);
	}
}