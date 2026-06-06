package es.elpajaroverde.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import es.elpajaroverde.enums.EstadoReserva;
import es.elpajaroverde.models.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long>{
    List<Reserva> findByCliente_IdCliente(Long idCliente);

    List<Reserva> findByCasa_IdCasa(Long idCasa);
    

    List<Reserva> findByEstado(EstadoReserva estado);

    long countByEstado(EstadoReserva estado);

    boolean existsByCasa_IdCasaAndEstadoInAndFechaInicioLessThanAndFechaFinGreaterThan(
            Long idCasa,
            List<EstadoReserva> estados,
            LocalDate requestedFin,
            LocalDate requestedInicio
        );
    
    // Para confirmar pago desde webhook
    Optional<Reserva> findByStripeCheckoutSessionId(String sessionId);

    // Para la página de valoración
    Optional<Reserva> findByReviewToken(String reviewToken);

    // Carga completa con JOIN FETCH 
    @Query("SELECT r FROM Reserva r JOIN FETCH r.cliente JOIN FETCH r.casa WHERE r.idReserva = :id")
    Optional<Reserva> findByIdConDetalles(@Param("id") Long id);
}
