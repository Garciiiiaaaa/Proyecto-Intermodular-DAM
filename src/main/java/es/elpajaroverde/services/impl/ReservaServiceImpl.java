package es.elpajaroverde.services.impl;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.elpajaroverde.enums.EstadoPago;
import es.elpajaroverde.enums.EstadoReserva;
import es.elpajaroverde.enums.TipoEvento;
import es.elpajaroverde.models.Casa;
import es.elpajaroverde.models.Pago;
import es.elpajaroverde.models.Reserva;
import es.elpajaroverde.repositories.ReservaRepository;
import es.elpajaroverde.services.ILogService;
import es.elpajaroverde.services.IMailService;
import es.elpajaroverde.services.IPagoService;
import es.elpajaroverde.services.IReservaService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ReservaServiceImpl implements IReservaService {

	private ReservaRepository rep;
	private ILogService logService;
	private IPagoService pagoService;
	private IMailService mailService;

	public ReservaServiceImpl(ReservaRepository rep, ILogService logService, IPagoService pagoService,
			IMailService mailService) {
		super();
		this.rep = rep;
		this.logService = logService;
		this.pagoService = pagoService;
		this.mailService = mailService;
	}

	@Transactional
	@Override
	public Reserva crearReserva(Reserva reserva) {

		// Validar mínimo de noches
		int noches = (int) ChronoUnit.DAYS.between(reserva.getFechaInicio(), reserva.getFechaFin());
		if (noches < reserva.getCasa().getMinimoNoches()) {
			throw new IllegalArgumentException("El mínimo de noches es " + reserva.getCasa().getMinimoNoches());
		}

		// Comprobar disponibilidad
		if (!estaDisponible(reserva.getCasa().getIdCasa(), reserva.getFechaInicio(), reserva.getFechaFin())) {
			throw new IllegalStateException("La casa no está disponible para esas fechas");
		}

		// Calcular y asignar precio
		reserva.setPrecioTotal(calcularPrecio(reserva));
		
		//Generar token de valoracion
		reserva.generarReviewToken();
		
		Reserva r = rep.save(reserva);
		logService.registrarEvento(r, TipoEvento.RESERVA_CREADA, "Se ha creado una nueva reserva");
		return r;
	}

	private BigDecimal calcularPrecio(Reserva reserva) {
		BigDecimal total = BigDecimal.ZERO;
		LocalDate dia = reserva.getFechaInicio();
		Casa casa = reserva.getCasa();

		while (dia.isBefore(reserva.getFechaFin())) {
			DayOfWeek dow = dia.getDayOfWeek();
			boolean esFinDeSemana = dow == DayOfWeek.FRIDAY || dow == DayOfWeek.SATURDAY;
			total = total.add(esFinDeSemana ? casa.getPrecioFinDeSemana() : casa.getPrecioEntreSemana());
			dia = dia.plusDays(1);
		}
		return total;
	}

	@Transactional(readOnly = true)
	@Override
	public Reserva buscarPorId(Long idReserva) {
		return rep.findById(idReserva)
				.orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada con id: " + idReserva));
	}

	@Transactional(readOnly = true)
	@Override
	public Reserva buscarPorStripeSessionId(String sessionId) {
		return rep.findByStripeCheckoutSessionId(sessionId)
				.orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada para sesion: " + sessionId));
	}

	@Transactional(readOnly = true)
	@Override
	public Reserva obtenerConDetalles(Long idReserva) {
		return rep.findByIdConDetalles(idReserva)
				.orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada con el id: " + idReserva));
	}

	@Transactional(readOnly = true)
	@Override
	public Reserva buscarPorReviewToken(String token) {
		return rep.findByReviewToken(token)
				.orElseThrow(() -> new EntityNotFoundException("Reserca no encontrada con ReviewToken: " + token));
	}

	@Transactional(readOnly = true)
	@Override
	public List<Reserva> listarReservasPorCliente(Long idCliente) {
		return rep.findByCliente_IdCliente(idCliente);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Reserva> listarReservasPorCasa(Long idCasa) {
		return rep.findByCasa_IdCasa(idCasa);
	}

	private void actualizarEstado(Long idReserva, EstadoReserva nuevoEstado) {
		Reserva r = rep.findById(idReserva)
				.orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada: " + idReserva));
		r.setEstado(nuevoEstado);
		rep.save(r);

	}

	@Transactional
	@Override
	public void confirmarPago(Long idReserva, String stripePaymentIntentId, String metodoPago) {
		Reserva r = rep.findById(idReserva)
				.orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada con el id: " + idReserva));

		if (r.getEstado() != EstadoReserva.PENDIENTE) {
			throw new IllegalStateException("Solo se pueden confirmar reservas en estado PENDIENTE");
		}
		if (pagoService.existePagoPorReserva(idReserva)) {
			throw new IllegalStateException("Ya existe un pago para esta reserva");
		}

		r.setEstado(EstadoReserva.CONFIRMADA);
		rep.save(r);

		Pago pago = new Pago(r, LocalDateTime.now(), r.getPrecioTotal(), metodoPago, EstadoPago.COMPLETADO,
				stripePaymentIntentId, null
		);
		Pago pagoPersistido = pagoService.crearPago(pago);

		Reserva reservaConDetalles = obtenerConDetalles(idReserva);
		mailService.enviarConfirmacionReserva(reservaConDetalles);

		logService.registrarEvento(r, TipoEvento.PAGO_COMPLETADO,
				"Pago confirmado con id: " + pagoPersistido.getIdPago());

	}

	@Transactional(readOnly = true)
	@Override
	public boolean estaDisponible(Long idCasa, LocalDate fechaInicio, LocalDate fechaFin) {
		return !rep.existsByCasa_IdCasaAndEstadoInAndFechaInicioLessThanAndFechaFinGreaterThan(idCasa,
				Arrays.asList(EstadoReserva.PENDIENTE, EstadoReserva.CONFIRMADA), fechaFin, fechaInicio);
	}

	@Transactional
	@Override
	public void cancelarReserva(Long idReserva) {

		Reserva r = buscarPorId(idReserva);

		if (r.getEstado() == EstadoReserva.CANCELADA) {
			throw new IllegalStateException("La reserva ya está cancelada");
		}

		// Si estaba confirmada, hay que reembolsar
		if (r.getEstado() == EstadoReserva.CONFIRMADA) {
			pagoService.actualizarEstadoPago(idReserva, EstadoPago.REEMBOLSADO);
		}

		actualizarEstado(idReserva, EstadoReserva.CANCELADA);
		logService.registrarEvento(r, TipoEvento.RESERVA_CANCELADA, "La reserva" + idReserva + " ha sido cancelada");
	}

	@Transactional(readOnly = true)
	@Override
	public List<Reserva> listarTodasLasReservas() {
		return rep.findAll();
	}

	@Transactional(readOnly = true)
	@Override
	public List<Reserva> listarReservasPorEstado(EstadoReserva estado) {
		return rep.findByEstado(estado);
	}

	@Transactional(readOnly = true)
	@Override
	public long contarReservasActivas() {
		return rep.countByEstado(EstadoReserva.CONFIRMADA);
	}

	@Transactional
	@Override
	public void confirmarPagoDesdeWebhook(String sessionId, String paymentIntentId, String metodoPago) {
		Reserva reserva = buscarPorStripeSessionId(sessionId);
		
		if (reserva.getEstado() == EstadoReserva.CONFIRMADA) {
		    return;
		}
		
		confirmarPago(reserva.getIdReserva(), paymentIntentId, metodoPago);

	}

	@Override
	public Reserva guardarReserva(Reserva reserva) {
		return rep.save(reserva);
	}

}
