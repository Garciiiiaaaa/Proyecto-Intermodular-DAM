package es.elpajaroverde.services;

import es.elpajaroverde.models.Reserva;

public interface IMailService {

	// Email principal — confirmación + enlace único de valoración
    void enviarConfirmacionReserva(Reserva reserva);

    // Email de cancelación
    void enviarCancelacionReserva(Reserva reserva);
    
    void enviarSolicitudValoracion(Reserva reserva);
}
