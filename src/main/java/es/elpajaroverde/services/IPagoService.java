package es.elpajaroverde.services;

import java.util.List;

import es.elpajaroverde.enums.EstadoPago;
import es.elpajaroverde.models.Pago;

public interface IPagoService {
	
    Pago crearPago(Pago pago);

    Pago buscarPorId(Long idPago);

    Pago buscarPorReserva(Long idReserva);

    void actualizarEstadoPago(Long idReserva, EstadoPago nuevoEstado); //Este metodo hace el reembolso si es necesario

    boolean existePagoPorReserva(Long idReserva);
    
    List<Pago> listarTodosLosPagos();

    List<Pago> listarPagosPorEstado(EstadoPago estado);
}
