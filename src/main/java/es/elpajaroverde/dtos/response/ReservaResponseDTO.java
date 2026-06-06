package es.elpajaroverde.dtos.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReservaResponseDTO {
    private Long idReserva;
    private String estadoReserva;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Integer numPersonas;
    private BigDecimal precioTotal;
    private String observaciones;
    private LocalDateTime fechaReserva;
    
    //Datos anidados
    private ClienteResumenDTO cliente;
    private CasaResumenDTO casa;
    
	public ReservaResponseDTO(Long idReserva, String estadoReserva, LocalDate fechaInicio, LocalDate fechaFin,
			Integer numPersonas, BigDecimal precioTotal, String observaciones, LocalDateTime fechaReserva,
			ClienteResumenDTO cliente, CasaResumenDTO casa) {
		super();
		this.idReserva = idReserva;
		this.estadoReserva = estadoReserva;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.numPersonas = numPersonas;
		this.precioTotal = precioTotal;
		this.observaciones = observaciones;
		this.fechaReserva = fechaReserva;
		this.cliente = cliente;
		this.casa = casa;
	}
    
	public ReservaResponseDTO() {

	}

	public Long getIdReserva() {
		return idReserva;
	}

	public void setIdReserva(Long idReserva) {
		this.idReserva = idReserva;
	}

	public String getEstadoReserva() {
		return estadoReserva;
	}

	public void setEstadoReserva(String estadoReserva) {
		this.estadoReserva = estadoReserva;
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

	public Integer getNumPersonas() {
		return numPersonas;
	}

	public void setNumPersonas(Integer numPersonas) {
		this.numPersonas = numPersonas;
	}

	public BigDecimal getPrecioTotal() {
		return precioTotal;
	}

	public void setPrecioTotal(BigDecimal precioTotal) {
		this.precioTotal = precioTotal;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public LocalDateTime getFechaReserva() {
		return fechaReserva;
	}

	public void setFechaReserva(LocalDateTime fechaReserva) {
		this.fechaReserva = fechaReserva;
	}

	public ClienteResumenDTO getCliente() {
		return cliente;
	}

	public void setCliente(ClienteResumenDTO cliente) {
		this.cliente = cliente;
	}

	public CasaResumenDTO getCasa() {
		return casa;
	}

	public void setCasa(CasaResumenDTO casa) {
		this.casa = casa;
	}
	
	
}
