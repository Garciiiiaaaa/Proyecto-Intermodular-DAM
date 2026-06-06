package es.elpajaroverde.services;

import com.stripe.exception.StripeException;
import com.stripe.model.Event;
import com.stripe.model.checkout.Session;

import es.elpajaroverde.models.Reserva;

public interface IStripeService {
	
	 // Crea la sesión y devuelve la URL de pago
    Session crearCheckoutSession(Reserva reserva, String successUrl, String cancelUrl) 
        throws StripeException;

    // Para recuperar detalles de la sesión desde el webhook
    Session recuperarSesion(String sessionId) throws StripeException;

    // Para validar que el webhook viene realmente de Stripe
    Event construirEvento(String payload, String sigHeader) throws StripeException;
    
}
