package es.elpajaroverde.dtos.request;

import java.time.LocalDate;

public class DisponibilidadRequestDTO {
	Long idCasa;
	LocalDate fechaInicio;
	LocalDate fechaFin;
	
	public DisponibilidadRequestDTO() {
		super();
	}

	public DisponibilidadRequestDTO(Long idCasa, LocalDate fechaInicio, LocalDate fechaFin) {
		super();
		this.idCasa = idCasa;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}

	public Long getIdCasa() {
		return idCasa;
	}

	public void setIdCasa(Long idCasa) {
		this.idCasa = idCasa;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}
}
