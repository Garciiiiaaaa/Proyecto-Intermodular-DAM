package es.elpajaroverde.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stripe.exception.StripeException;
import com.stripe.model.Refund;
import com.stripe.param.RefundCreateParams;

import es.elpajaroverde.enums.EstadoPago;
import es.elpajaroverde.enums.TipoEvento;
import es.elpajaroverde.models.Pago;
import es.elpajaroverde.repositories.PagoRepository;
import es.elpajaroverde.services.ILogService;
import es.elpajaroverde.services.IPagoService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class PagoServiceImpl implements IPagoService {

	private PagoRepository rep;
	private ILogService logService;
		
	public PagoServiceImpl(PagoRepository rep, ILogService logService) {
		super();
		this.rep = rep;
		this.logService = logService;
	}

	@Transactional
	@Override
	public Pago crearPago(Pago pago) {
		return rep.save(pago);
	}

	@Transactional(readOnly = true)
	@Override
	public Pago buscarPorId(Long idPago) {
		return rep.findById(idPago)
				.orElseThrow(()-> new EntityNotFoundException("No se ha encontrado pago con id: "+idPago));
	}

	@Transactional(readOnly = true)
	@Override
	public Pago buscarPorReserva(Long idReserva) {
		return rep.findByReserva_IdReserva(idReserva)
				.orElseThrow(()-> new EntityNotFoundException("No se ha encontrado pago para la reserva con id: "+idReserva));
	}
	
	@Transactional
	@Override
	public void actualizarEstadoPago(Long idReserva, EstadoPago nuevoEstado) {
	    Pago p = rep.findByReserva_IdReserva(idReserva)
	            .orElseThrow(() -> new EntityNotFoundException("Pago no encontrado para la reserva: " + idReserva));
	    
	 // Si el nuevo estado es REEMBOLSADO, primero lo procesa en Stripe
	    if (nuevoEstado == EstadoPago.REEMBOLSADO) {
	        if (p.getEstado() != EstadoPago.COMPLETADO) {
	            throw new IllegalStateException("Solo se pueden reembolsar pagos completados");
	        }
	        try {
	            RefundCreateParams params = RefundCreateParams.builder()
	                    .setPaymentIntent(p.getStripePaymentIntentId())
	                    .build();
	            Refund.create(params);
	            
	            logService.registrarEvento(p.getReserva(), TipoEvento.PAGO_REEMBOLSADO, 
	                    "Estado del pago"+ p.getIdPago() +" actualizado a: " + nuevoEstado);
	        } catch (StripeException e) {
	            logService.registrarEvento(p.getReserva(), TipoEvento.ERROR_PAGO,
	                    "Error al reembolsar: " + e.getMessage());
	            throw new RuntimeException("Error al procesar el reembolso con Stripe", e);
	        }
	    }

	    p.setEstado(nuevoEstado);
	    rep.save(p);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Pago> listarTodosLosPagos() {
		return rep.findAll();
	}

	@Transactional(readOnly = true)
	@Override
	public List<Pago> listarPagosPorEstado(EstadoPago estado) {
		return rep.findByEstado(estado);
	}

	@Override
	public boolean existePagoPorReserva(Long idReserva) {
		 return rep.findByReserva_IdReserva(idReserva).isPresent();
	}



}
