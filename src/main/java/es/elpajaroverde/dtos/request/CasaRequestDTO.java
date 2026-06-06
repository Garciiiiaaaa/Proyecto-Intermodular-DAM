package es.elpajaroverde.dtos.request;

import java.math.BigDecimal;

public class CasaRequestDTO {
	String nombre;
	String descripcion;
	Integer capacidad;
	BigDecimal precioEntreSemana;
	BigDecimal precioFinDeSemana;
	Integer minimoNoches;
	
	public CasaRequestDTO() {
		super();
	}

	public CasaRequestDTO(String nombre, String descripcion, Integer capacidad, BigDecimal precioEntreSemana,
			BigDecimal precioFinDeSemana, Integer minimoNoches) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.capacidad = capacidad;
		this.precioEntreSemana = precioEntreSemana;
		this.precioFinDeSemana = precioFinDeSemana;
		this.minimoNoches = minimoNoches;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(Integer capacidad) {
		this.capacidad = capacidad;
	}

	public BigDecimal getPrecioEntreSemana() {
		return precioEntreSemana;
	}

	public void setPrecioEntreSemana(BigDecimal precioEntreSemana) {
		this.precioEntreSemana = precioEntreSemana;
	}

	public BigDecimal getPrecioFinDeSemana() {
		return precioFinDeSemana;
	}

	public void setPrecioFinDeSemana(BigDecimal precioFinDeSemana) {
		this.precioFinDeSemana = precioFinDeSemana;
	}

	public Integer getMinimoNoches() {
		return minimoNoches;
	}

	public void setMinimoNoches(Integer minimoNoches) {
		this.minimoNoches = minimoNoches;
	}

}
