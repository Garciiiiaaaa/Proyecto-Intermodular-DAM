package es.elpajaroverde.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import es.elpajaroverde.models.Casa;

public interface CasaRepository extends JpaRepository<Casa, Long>{

	boolean existsById(Long id);
	
}
