package es.elpajaroverde.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import es.elpajaroverde.models.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long>{

	Optional<Admin> findAdminByEmail(String email);
}
