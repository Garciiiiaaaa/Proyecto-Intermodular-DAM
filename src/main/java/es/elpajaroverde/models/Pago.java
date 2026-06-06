package es.elpajaroverde.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import es.elpajaroverde.enums.EstadoPago;

@Entity
@Table(name = "pago")
public class Pago {

	@Id
	@Column(name = "id_pago")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idPago;

	@OneToOne(fetch = FetchType.LAZY)
	@NotNull
	@JoinColumn(name = "id_reserva", unique = true)
	private Reserva reserva;

	@NotNull
	@Column(name = "fecha_pago")
	private LocalDateTime fechaPago;

	@NotNull
	@Column(precision = 10, scale = 2)
	private BigDecimal importe;

	@Column(name = "metodo_pago")
	private String metodoPago;

	@Enumerated(EnumType.STRING)
	@NotNull
	@Column
	private EstadoPago estado = EstadoPago.PENDIENTE;

	// Campos Stripe
	@Column(name = "stripe_payment_intent_id", unique = true)
	private String stripePaymentIntentId;

	@Column(name = "stripe_customer_id")
	private String stripeCustomerId;

	public Pago(@NotNull Reserva reserva, @NotNull LocalDateTime fechaPago, @NotNull BigDecimal importe,
			String metodoPago, @NotNull EstadoPago estado, String stripePaymentIntentId,
			String stripeCustomerId) {
		super();
		this.reserva = reserva;
		this.fechaPago = fechaPago;
		this.importe = importe;
		this.metodoPago = metodoPago;
		this.estado = estado;
		this.stripePaymentIntentId = stripePaymentIntentId;
		this.stripeCustomerId = stripeCustomerId;
	}
	
	public Pago() {
		
	}

	public Long getIdPago() {
		return idPago;
	}

	public Reserva getReserva() {
		return reserva;
	}

	public void setReserva(Reserva reserva) {
		this.reserva = reserva;
	}

	public LocalDateTime getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(LocalDateTime fechaPago) {
		this.fechaPago = fechaPago;
	}

	public BigDecimal getImporte() {
		return importe;
	}

	public void setImporte(BigDecimal importe) {
		this.importe = importe;
	}

	public String getMetodoPago() {
		return metodoPago;
	}

	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
	}

	public EstadoPago getEstado() {
		return estado;
	}

	public void setEstado(EstadoPago estado) {
		this.estado = estado;
	}

	public String getStripePaymentIntentId() {
		return stripePaymentIntentId;
	}

	public void setStripePaymentIntentId(String stripePaymentIntentId) {
		this.stripePaymentIntentId = stripePaymentIntentId;
	}

	public String getStripeCustomerId() {
		return stripeCustomerId;
	}

	public void setStripeCustomerId(String stripeCustomerId) {
		this.stripeCustomerId = stripeCustomerId;
	}
	
	
	
}