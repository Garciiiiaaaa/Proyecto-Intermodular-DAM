package es.elpajaroverde.dtos.response;

import java.time.LocalDateTime;

public class AdminResponseDTO {
	Long idAdmin;
	String nombre;
	String email;
	LocalDateTime ultimoLogin;
	
	public AdminResponseDTO() {
		super();
	}

	public AdminResponseDTO(Long idAdmin, String nombre, String email, LocalDateTime ultimoLogin) {
		super();
		this.idAdmin = idAdmin;
		this.nombre = nombre;
		this.email = email;
		this.ultimoLogin = ultimoLogin;
	}

	public Long getIdAdmin() {
		return idAdmin;
	}

	public void setIdAdmin(Long idAdmin) {
		this.idAdmin = idAdmin;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDateTime getUltimoLogin() {
		return ultimoLogin;
	}

	public void setUltimoLogin(LocalDateTime ultimoLogin) {
		this.ultimoLogin = ultimoLogin;
	}
}
