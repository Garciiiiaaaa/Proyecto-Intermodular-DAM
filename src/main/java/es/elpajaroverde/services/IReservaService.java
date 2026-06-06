package es.elpajaroverde.services;

import java.time.LocalDate;
import java.util.List;

import es.elpajaroverde.enums.EstadoReserva;
import es.elpajaroverde.models.Reserva;

public interface IReservaService {
	
	Reserva guardarReserva(Reserva reserva);
	// Creación de reserva (flujo principal del cliente)
    Reserva crearReserva(Reserva reserva);
    // Búsquedas
    Reserva buscarPorId(Long idReserva);
    
    //para el webhook
    Reserva buscarPorStripeSessionId(String sessionId);
    void confirmarPagoDesdeWebhook(String sessionId, String paymentIntentId, String metodoPago);
    
    Reserva obtenerConDetalles(Long idReserva);
    
    //para la página de valoración
    Reserva buscarPorReviewToken(String token);
    
    List<Reserva> listarReservasPorCliente(Long idCliente);
    
    List<Reserva> listarReservasPorCasa(Long idCasa);

    // Gestión de estado
    //void actualizarEstado(Long idReserva, EstadoReserva nuevoEstado);
    
    void confirmarPago(Long idReserva, String stripePaymentIntentId, String metodoPago);

    // Disponibilidad
    boolean estaDisponible(Long idCasa, LocalDate fechaInicio, LocalDate fechaFin);

    // Cancelaciones
    void cancelarReserva(Long idReserva);

    // Para el Admin
    List<Reserva> listarTodasLasReservas();
    
    List<Reserva> listarReservasPorEstado(EstadoReserva estado);
    
    long contarReservasActivas();
    
    
}
