package es.elpajaroverde.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

import es.elpajaroverde.enums.TipoEvento;

@Entity
@Table(name = "logs")
public class Log {

	@Id
	@Column(name="id_log")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idLog;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_reserva")
	private Reserva reserva; // nullable = true si hay logs generales

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "tipo_evento")
	private TipoEvento tipoEvento; 

	@Column
	private String descripcion;

	@NotNull
	@Column
	private LocalDateTime fecha;

	@PrePersist
    public void prePersist() {
        this.fecha = LocalDateTime.now();
    }
	
	public Log(Reserva reserva, @NotNull TipoEvento tipoEvento, String descripcion) {
		this.reserva = reserva;
		this.tipoEvento = tipoEvento;
		this.descripcion = descripcion;
	}
	
	public Log() {

	}

	public Long getIdLog() {
		return idLog;
	}

	public Reserva getReserva() {
		return reserva;
	}

	public void setReserva(Reserva reserva) {
		this.reserva = reserva;
	}

	public TipoEvento getTipoEvento() {
		return tipoEvento;
	}

	public void setTipoEvento(TipoEvento tipoEvento) {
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
	
	
	
}