package es.elpajaroverde.dtos.response;

import java.time.LocalDateTime;

public class LogResponseDTO {
	Long idLog;
	String tipoEvento;
	String descripcion;
	LocalDateTime fecha;
	Long idReserva;         
	
	public LogResponseDTO() {
		super();
	}

	public LogResponseDTO(Long idLog, String tipoEvento, String descripcion, LocalDateTime fecha,
			Long idReserva) {
		super();
		this.idLog = idLog;
		this.tipoEvento = tipoEvento;
		this.descripcion = descripcion;
		this.fecha = fecha;
		this.idReserva = idReserva;
	}

	public Long getIdLog() {
		return idLog;
	}

	public void setIdLog(Long idLog) {
		this.idLog = idLog;
	}

	public String getTipoEvento() {
		return tipoEvento;
	}

	public void setTipoEvento(String tipoEvento) {
		this.tipoEvento = tipoEvento;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public Long getIdReserva() {
		return idReserva;
	}

	public void setIdReserva(Long idReserva) {
		this.idReserva = idReserva;
	}
}
