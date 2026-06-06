package es.elpajaroverde.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "admins")
public class Admin {

	@Id
	@Column(name="id_admin")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idAdmin;

	@Email
	@NotBlank
	@Column
	private String email;

	@NotBlank
	@Column
	private String password; // Se guardará encriptado con BCrypt

	@NotBlank
	@Column
	private String nombre;

	@Column(name = "ultimo_login")
	private LocalDateTime ultimoLogin;

	@Column
	private Boolean activo = true;

	public Admin(@Email @NotBlank String email, @NotBlank String password, @NotBlank String nombre, LocalDateTime ultimoLogin,
			Boolean activo) {
		this.email = email;
		this.password = password;
		this.nombre = nombre;
		this.ultimoLogin = ultimoLogin;
		this.activo = activo;
	}

	public Admin() {

	}

	public Long getIdAdmin() {
		return idAdmin;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}
	/*
	public void setPassword(String password) {
		this.password = password;
	}*/

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDateTime getUltimoLogin() {
		return ultimoLogin;
	}

	public void setUltimoLogin(LocalDateTime ultimoLogin) {
		this.ultimoLogin = ultimoLogin;
	}

	public Boolean getActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	
}