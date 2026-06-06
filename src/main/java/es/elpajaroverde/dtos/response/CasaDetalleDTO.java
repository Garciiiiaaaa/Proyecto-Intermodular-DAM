package es.elpajaroverde.dtos.response;

import java.math.BigDecimal;
import java.util.List;

public class CasaDetalleDTO {
	Long idCasa;
	String nombre;
	String descripcion;
	Integer capacidad;
	BigDecimal precioEntreSemana;
	BigDecimal precioFinDeSemana;
	Integer minimoNoches;
	Double puntuacionMedia;
	List<ValoracionResumenDTO> valoraciones;
	
	public CasaDetalleDTO() {
		super();
	}

	public CasaDetalleDTO(Long idCasa, String nombre, String descripcion, Integer capacidad,
			BigDecimal precioEntreSemana, BigDecimal precioFinDeSemana, Integer minimoNoches, Double puntuacionMedia,
			List<ValoracionResumenDTO> valoraciones) {
		super();
		this.idCasa = idCasa;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.capacidad = capacidad;
		this.precioEntreSemana = precioEntreSemana;
		this.precioFinDeSemana = precioFinDeSemana;
		this.minimoNoches = minimoNoches;
		this.puntuacionMedia = puntuacionMedia;
		this.valoraciones = valoraciones;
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

	public Double getPuntuacionMedia() {
		return puntuacionMedia;
	}

	public void setPuntuacionMedia(Double puntuacionMedia) {
		this.puntuacionMedia = puntuacionMedia;
	}

	public List<ValoracionResumenDTO> getValoraciones() {
		return valoraciones;
	}

	public void setValoraciones(List<ValoracionResumenDTO> valoraciones) {
		this.valoraciones = valoraciones;
	}

}
