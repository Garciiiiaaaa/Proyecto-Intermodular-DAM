package es.elpajaroverde.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import es.elpajaroverde.models.Mensaje;

public interface MensajeRepository extends JpaRepository<Mensaje, Long>{

	List<Mensaje> findByLeidoFalse();
	
	long countByLeidoFalse();
	
}
