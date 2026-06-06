package es.elpajaroverde.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stripe.model.Event;
import com.stripe.model.StripeObject;
import com.stripe.model.checkout.Session;

import es.elpajaroverde.services.IReservaService;
import es.elpajaroverde.services.IStripeService;

@RestController
@RequestMapping("/webhook")
public class StripeWebhookController {

	private final IStripeService stripeService;
	private final IReservaService reservaService;

	public StripeWebhookController(IStripeService stripeService, IReservaService reservaService) {
		this.stripeService = stripeService;
		this.reservaService = reservaService;
	}

	@PostMapping("/stripe")
	public ResponseEntity<String> recibirEvento(@RequestBody String payload,
			@RequestHeader("Stripe-Signature") String sigHeader // Stripe firma cada llamada
	) {

		Event evento;

		// Si la firma no cuadra, construirEvento() lanza excepción
		try {
			evento = stripeService.construirEvento(payload, sigHeader);
		} catch (Exception e) {
			// Firma inválida 
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Firma inválida: " + e.getMessage());
		}

		// Stripe envía muchos tipos de eventos, solo me interesa este
		if ("checkout.session.completed".equals(evento.getType())) {

			// Extraer la sesión del evento
			StripeObject stripeObject = evento.getDataObjectDeserializer().getObject().orElse(null);

			if (stripeObject instanceof Session session) {

				String sessionId = session.getId();
				String paymentIntentId = session.getPaymentIntent();
				String metodoPago = "card"; // Stripe lo devuelve en session.getPaymentMethodTypes()

				// Confirmar el pago
				// busca la reserva por sessionId y la marca como CONFIRMADA
				try {

					reservaService.confirmarPagoDesdeWebhook(sessionId, paymentIntentId, metodoPago);
				} catch (Exception e) {
					// Si falla, devuelvo codigo 500 y Stripe reintentará automáticamente
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							.body("Error al confirmar reserva: " + e.getMessage());
				}
			}
		}

		return ResponseEntity.ok("Evento recibido");
	}
}
