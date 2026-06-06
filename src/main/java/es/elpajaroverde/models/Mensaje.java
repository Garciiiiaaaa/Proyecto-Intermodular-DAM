package es.elpajaroverde.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "mensajes")
public class Mensaje {

	@Id
	@Column(name = "id_mensaje")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idMensaje;

	@Column
	private String nombre;

	@Email
	@Column
	private String email;

	@NotBlank
	@Column
	private String contenido;

	@NotNull
	@Column(name = "fecha_envio")
	private LocalDateTime fechaEnvio = LocalDateTime.now();

	@Column
	private Boolean leido = false;

	public Mensaje(String nombre, @Email String email, @NotBlank String contenido,
			@NotNull LocalDateTime fechaEnvio,
			Boolean leido) {
		this.nombre = nombre;
		this.email = email;
		this.contenido = contenido;
		this.fechaEnvio = fechaEnvio;
		this.leido = leido;
	}

	public Mensaje() {

	}

	public Long getIdMensaje() {
		return idMensaje;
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

	public String getContenido() {
		return contenido;
	}

	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	public LocalDateTime getFechaEnvio() {
		return fechaEnvio;
	}

	public void setFechaEnvio(LocalDateTime fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}

	public Boolean getLeido() {
		return leido;
	}

	public void setLeido(Boolean leido) {
		this.leido = leido;
	}

	
	
}
