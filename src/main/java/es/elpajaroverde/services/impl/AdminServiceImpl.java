package es.elpajaroverde.services.impl;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.elpajaroverde.models.Admin;
import es.elpajaroverde.repositories.AdminRepository;
import es.elpajaroverde.services.IAdminService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class AdminServiceImpl implements IAdminService {

	private AdminRepository rep;

	public AdminServiceImpl(AdminRepository rep) {
		super();
		this.rep = rep;
	}

	@Transactional(readOnly = true)
	@Override
	public Admin buscarPorEmail(String email) {
		return rep.findAdminByEmail(email)
				.orElseThrow(()-> new EntityNotFoundException("No existe ningun usuario con el email: "+email));
	}

	@Transactional
	@Override
	public void actualizarUltimoLogin(Long idAdmin) {
		Admin admin = rep.findById(idAdmin)
				.orElseThrow(()-> new EntityNotFoundException("No existe un admin con el id "+idAdmin));
		admin.setUltimoLogin(LocalDateTime.now());
		rep.save(admin);
	}

	@Transactional
	@Override
	public Admin guardarAdmin(Admin admin) {
		return rep.save(admin);
	}

}
