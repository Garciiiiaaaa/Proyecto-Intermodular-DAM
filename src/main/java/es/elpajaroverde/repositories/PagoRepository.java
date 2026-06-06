package es.elpajaroverde.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import es.elpajaroverde.enums.EstadoPago;
import es.elpajaroverde.models.Pago;

public interface PagoRepository extends JpaRepository<Pago, Long>{

    Optional<Pago> findByReserva_IdReserva(Long idReserva);

    Optional<Pago> findByStripePaymentIntentId(String paymentIntentId);
    
    List<Pago> findByEstado(EstadoPago  estado);
	
}
