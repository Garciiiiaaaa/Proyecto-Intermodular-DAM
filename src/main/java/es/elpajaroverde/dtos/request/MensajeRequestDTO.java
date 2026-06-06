package es.elpajaroverde.dtos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class MensajeRequestDTO {
	@NotBlank(message = "El nombre es obligatorio")
	String nombre;
	
	@Email(message = "El email no es válido")
	@NotBlank(message = "El email es obligatorio")
	String email;
	
	@NotBlank(message = "El mensaje es obligatorio")
	String contenido;
	
	public MensajeRequestDTO() {
		super();
	}

	public MensajeRequestDTO(String nombre, String email, String contenido) {
		super();
		this.nombre = nombre;
		this.email = email;
		this.contenido = contenido;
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

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}
