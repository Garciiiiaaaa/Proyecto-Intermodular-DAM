package es.elpajaroverde.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import es.elpajaroverde.models.Admin;
import es.elpajaroverde.repositories.AdminRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	private AdminRepository rep;

	public CustomUserDetailsService(AdminRepository rep) {
		super();
		this.rep = rep;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		Admin usuario = rep.findAdminByEmail(email).orElseThrow(
				() -> new EntityNotFoundException("No se ha encontrado ningun usuario con el nombre: " + email));

		return User.builder().username(usuario.getEmail()).password(usuario.getPassword()).build();

	}
}
