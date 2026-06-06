package es.elpajaroverde.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "valoraciones")
public class Valoracion {

	@Id
	@Column(name="id_valoracion")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idValoracion;

	@OneToOne(fetch = FetchType.LAZY)
	@NotNull
	@JoinColumn(name = "id_reserva", unique = true)
	private Reserva reserva;

	@Column
	@NotNull
	@Min(1) @Max(5)
	private Integer puntuacion; // 1 a 5 o 1 a 10

	@Column
	private String comentario;

	@Column(name = "fecha")
	private LocalDateTime fecha = LocalDateTime.now();

	public Valoracion(@NotNull Reserva reserva, @NotNull Integer puntuacion, String comentario,
			LocalDateTime fecha) {
		this.reserva = reserva;
		this.puntuacion = puntuacion;
		this.comentario = comentario;
		this.fecha = fecha;
	}
	
	public Valoracion() {

	}

	public Long getIdValoracion() {
		return idValoracion;
	}

	public Reserva getReserva() {
		return reserva;
	}

	public void setReserva(Reserva reserva) {
		this.reserva = reserva;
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
	
	
}