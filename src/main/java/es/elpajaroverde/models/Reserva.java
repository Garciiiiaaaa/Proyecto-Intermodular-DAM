package es.elpajaroverde.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import es.elpajaroverde.enums.EstadoReserva;

@Entity
@Table(name = "reservas")
public class Reserva {

	@Id
	@Column(name = "id_reserva")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idReserva;

	@ManyToOne(fetch = FetchType.LAZY)
	@NotNull
	@JoinColumn(name = "id_cliente")
	private Cliente cliente;

	@ManyToOne(fetch = FetchType.LAZY)
	@NotNull
	@JoinColumn(name = "id_casa")
	private Casa casa;

	@NotNull
	@Column(name = "fecha_inicio")
	private LocalDate fechaInicio;

	@NotNull
	@Column(name = "fecha_fin")
	private LocalDate fechaFin;

	@Column(name = "fecha_reserva")
	private LocalDateTime fechaReserva;// = LocalDateTime.now();

	@Enumerated(EnumType.STRING)
	@NotNull
	@Column
	private EstadoReserva estado;// = EstadoReserva.PENDIENTE;

	@NotNull
	@Column(name = "num_personas")
	private Integer numPersonas;

	@NotNull
	@Column(name = "precio_total", precision = 10, scale = 2)
	private BigDecimal precioTotal;

	@Column
	private String observaciones;

	// Campos Stripe y valoración
	@Column(name = "stripe_checkout_session_id", unique = true)
	private String stripeCheckoutSessionId;

	@Column(name = "review_token", length = 64, unique = true)
	private String reviewToken;

	// Método helper para generar token
	public void generarReviewToken() {
		this.reviewToken = UUID.randomUUID().toString();
	}
	
    @PrePersist
    public void prePersist() {
        this.fechaReserva = LocalDateTime.now();
        this.estado = EstadoReserva.PENDIENTE;
        this.reviewToken = UUID.randomUUID().toString();
    }

	public Reserva(@NotNull Cliente cliente, @NotNull Casa casa, @NotNull LocalDate fechaInicio,
			@NotNull LocalDate fechaFin, @NotNull Integer numPersonas, @NotNull BigDecimal precioTotal,
			String observaciones) {
		this.cliente = cliente;
		this.casa = casa;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.numPersonas = numPersonas;
		this.precioTotal = precioTotal;
		this.observaciones = observaciones;
	}

	public Reserva() {

	}

	public Long getIdReserva() {
		return idReserva;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Casa getCasa() {
		return casa;
	}

	public void setCasa(Casa casa) {
		this.casa = casa;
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

	public LocalDateTime getFechaReserva() {
		return fechaReserva;
	}

	public void setFechaReserva(LocalDateTime fechaReserva) {
		this.fechaReserva = fechaReserva;
	}

	public EstadoReserva getEstado() {
		return estado;
	}

	public void setEstado(EstadoReserva estado) {
		this.estado = estado;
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

	public String getStripeCheckoutSessionId() {
		return stripeCheckoutSessionId;
	}

	public void setStripeCheckoutSessionId(String stripeCheckoutSessionId) {
		this.stripeCheckoutSessionId = stripeCheckoutSessionId;
	}

	public String getReviewToken() {
		return reviewToken;
	}

}