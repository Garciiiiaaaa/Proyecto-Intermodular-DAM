package es.elpajaroverde.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;


@Entity
@Table(name = "casa")
public class Casa {

	@Id
	@Column(name="id_casa")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idCasa;

	@NotBlank
	@Column
	private String nombre;
	
	@NotBlank
	@Column
	private String descripcion;

	@NotNull
	@Column
	private Integer capacidad;

	@NotNull
    @Column(name = "precio_entre_semana", precision = 10, scale = 2)
    private BigDecimal precioEntreSemana;  // 150 €

    @NotNull
    @Column(name = "precio_fin_semana", precision = 10, scale = 2)
    private BigDecimal precioFinDeSemana;  // 220 €

    @NotNull
    @Column(name = "minimo_noches", nullable = false)
    private Integer minimoNoches;  // 2

	public Casa(@NotBlank String nombre, @NotBlank String descripcion, @NotNull Integer capacidad,
			@NotNull BigDecimal precioEntreSemana, @NotNull BigDecimal precioFinDeSemana, @NotNull Integer minimoNoches) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.capacidad = capacidad;
		this.precioEntreSemana = precioEntreSemana;
		this.precioFinDeSemana = precioFinDeSemana;
		this.minimoNoches = minimoNoches;
	}
    
	public Casa() {

	}

	public Long getIdCasa() {
		return idCasa;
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