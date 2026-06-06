package es.elpajaroverde.dtos.response;

import java.math.BigDecimal;

public class DisponibilidadResponseDTO {
	boolean disponible;
	BigDecimal precioEstimado;  
	Integer noches;
	
	public DisponibilidadResponseDTO() {
		super();
	}

	public DisponibilidadResponseDTO(boolean disponible, BigDecimal precioEstimado, Integer noches) {
		super();
		this.disponible = disponible;
		this.precioEstimado = precioEstimado;
		this.noches = noches;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public BigDecimal getPrecioEstimado() {
		return precioEstimado;
	}

	public void setPrecioEstimado(BigDecimal precioEstimado) {
		this.precioEstimado = precioEstimado;
	}

	public Integer getNoches() {
		return noches;
	}

	public void setNoches(Integer noches) {
		this.noches = noches;
	}
}
