package es.elpajaroverde.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import es.elpajaroverde.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{

	Optional<Cliente> findClienteByEmail(String email);
	
}
