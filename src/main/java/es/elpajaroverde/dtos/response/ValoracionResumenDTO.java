package es.elpajaroverde.dtos.response;

import java.time.LocalDateTime;

public class ValoracionResumenDTO {
	Integer puntuacion;
	String comentario;
	LocalDateTime fecha;
	String nombreCliente;   
	
	public ValoracionResumenDTO() {
		super();
	}

	public ValoracionResumenDTO(Integer puntuacion, String comentario, LocalDateTime fecha,
			String nombreCliente) {
		super();
		this.puntuacion = puntuacion;
		this.comentario = comentario;
		this.fecha = fecha;
		this.nombreCliente = nombreCliente;
	}

	public Integer getPuntuacion() {
		return puntuacion;
	}

	public void setPuntuacion(Integer puntuacion) {
		this.puntuacion = puntuacion;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
}
