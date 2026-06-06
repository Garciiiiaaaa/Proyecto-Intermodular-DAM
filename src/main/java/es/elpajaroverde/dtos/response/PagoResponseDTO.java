package es.elpajaroverde.dtos.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PagoResponseDTO {
	Long idPago;
	BigDecimal importe;
	String estado;     // PENDIENTE, COMPLETADO, REEMBOLSADO
	String metodoPago;
	LocalDateTime fechaPago;
	Long idReserva;
	
	public PagoResponseDTO() {
		super();
	}

	public PagoResponseDTO(Long idPago, BigDecimal importe, String estado, String metodoPago,
			LocalDateTime fechaPago, Long idReserva) {
		super();
		this.idPago = idPago;
		this.importe = importe;
		this.estado = estado;
		this.metodoPago = metodoPago;
		this.fechaPago = fechaPago;
		this.idReserva = idReserva;
	}

	public Long getIdPago() {
		return idPago;
	}

	public void setIdPago(Long idPago) {
		this.idPago = idPago;
	}

	public BigDecimal getImporte() {
		return importe;
	}

	public void setImporte(BigDecimal importe) {
		this.importe = importe;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getMetodoPago() {
		return metodoPago;
	}

	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
	}

	public LocalDateTime getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(LocalDateTime fechaPago) {
		this.fechaPago = fechaPago;
	}

	public Long getIdReserva() {
		return idReserva;
	}

	public void setIdReserva(Long idReserva) {
		this.idReserva = idReserva;
	}
}
