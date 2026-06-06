package es.elpajaroverde.dtos.response;

import java.math.BigDecimal;

public class CasaResumenDTO {
    private Long idCasa;
    private String nombre;
    private Integer capacidad;
    private Integer minimoNoches;
    private BigDecimal precioEntreSemana;
    private BigDecimal precioFinDeSemana;
    
	public CasaResumenDTO(Long idCasa, String nombre, Integer capacidad, Integer minimoNoches,
			BigDecimal precioEntreSemana, BigDecimal precioFinDeSemana) {
		super();
		this.idCasa = idCasa;
		this.nombre = nombre;
		this.capacidad = capacidad;
		this.minimoNoches = minimoNoches;
		this.precioEntreSemana = precioEntreSemana;
		this.precioFinDeSemana = precioFinDeSemana;
	}
	
	public CasaResumenDTO() {

	}

	public Long getIdCasa() {
		return idCasa;
	}

	public void setIdCasa(Long idCasa) {
		this.idCasa = idCasa;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(Integer capacidad) {
		this.capacidad = capacidad;
	}

	public Integer getMinimoNoches() {
		return minimoNoches;
	}

	public void setMinimoNoches(Integer minimoNoches) {
		this.minimoNoches = minimoNoches;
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
    
	
}

