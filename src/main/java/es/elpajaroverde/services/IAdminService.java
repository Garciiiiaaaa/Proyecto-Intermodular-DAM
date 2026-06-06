package es.elpajaroverde.services;

import es.elpajaroverde.models.Admin;

public interface IAdminService {

	Admin buscarPorEmail(String email);
    
	// boolean validarCredenciales(String email, String password); hacer con spring security
    
    void actualizarUltimoLogin(Long idAdmin);
    
    Admin guardarAdmin(Admin admin);   // Solo para creación inicial
}
