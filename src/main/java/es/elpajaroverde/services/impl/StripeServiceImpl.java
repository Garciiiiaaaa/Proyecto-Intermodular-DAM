package es.elpajaroverde.services.impl;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import com.stripe.param.checkout.SessionCreateParams;

import es.elpajaroverde.models.Reserva;
import es.elpajaroverde.services.IStripeService;
import jakarta.annotation.PostConstruct;

@Service
public class StripeServiceImpl implements IStripeService {

    @Value("${stripe.secret.key}")
    private String stripeApiKey;

    @Value("${stripe.webhook.secret}")
    private String webhookSecret;

    @PostConstruct
    private void init() {
        Stripe.apiKey = stripeApiKey;
    }
	
	@Override
	public Session crearCheckoutSession(Reserva reserva, String successUrl, String cancelUrl) throws StripeException {
		  long amountCents = reserva.getPrecioTotal()
	                .multiply(BigDecimal.valueOf(100))
	                .longValue();

	        String descripcion = String.format("Del %s al %s · %d persona%s",
	                reserva.getFechaInicio(), reserva.getFechaFin(),
	                reserva.getNumPersonas(), reserva.getNumPersonas() > 1 ? "s" : "");

	        SessionCreateParams params = SessionCreateParams.builder()
	                .setMode(SessionCreateParams.Mode.PAYMENT)
	                .setClientReferenceId(String.valueOf(reserva.getIdReserva()))
	                .setCustomerCreation(SessionCreateParams.CustomerCreation.ALWAYS)
	                .setCustomerEmail(reserva.getCliente().getEmail())
	                .setSuccessUrl(successUrl)
	                .setCancelUrl(cancelUrl)
	                .addLineItem(SessionCreateParams.LineItem.builder()
	                        .setQuantity(1L)
	                        .setPriceData(SessionCreateParams.LineItem.PriceData.builder()
	                                .setCurrency("eur")
	                                .setUnitAmount(amountCents)
	                                .setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder()
	                                        .setName("Reserva El Pájaro Verde")
	                                        .setDescription(descripcion)
	                                        .build())
	                                .build())
	                        .build())
	                .build();
	        return Session.create(params);
	}

	@Override
	public Session recuperarSesion(String sessionId) throws StripeException {
		return Session.retrieve(sessionId);
	}

	@Override
	public Event construirEvento(String payload, String sigHeader) throws StripeException {
		return Webhook.constructEvent(payload, sigHeader, webhookSecret);
	}

}
