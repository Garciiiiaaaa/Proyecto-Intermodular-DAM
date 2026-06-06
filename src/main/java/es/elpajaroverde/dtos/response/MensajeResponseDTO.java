package es.elpajaroverde.dtos.response;

import java.time.LocalDateTime;

public class MensajeResponseDTO {
	Long idMensaje;
	String email;
	String asunto;
	String contenido;
	LocalDateTime fechaEnvio;
	Boolean leido;
	
	public MensajeResponseDTO() {
		super();
	}

	public MensajeResponseDTO(Long idMensaje, String email, String asunto, String contenido,
			LocalDateTime fechaEnvio, Boolean leido) {
		super();
		this.idMensaje = idMensaje;
		this.email = email;
		this.asunto = asunto;
		this.contenido = contenido;
		this.fechaEnvio = fechaEnvio;
		this.leido = leido;
	}

	public Long getIdMensaje() {
		return idMensaje;
	}

	public void setIdMensaje(Long idMensaje) {
		this.idMensaje = idMensaje;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAsunto() {
		return asunto;
	}

	public void setAsunto(String asunto) {
		this.asunto = asunto;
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
