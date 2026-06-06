package es.elpajaroverde.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import es.elpajaroverde.models.Valoracion;

public interface ValoracionRepository extends JpaRepository<Valoracion, Long>{

    Optional<Valoracion> findByReserva_IdReserva(Long idReserva);

    // navega reserva.casa.idCasa
    List<Valoracion> findByReserva_Casa_IdCasa(Long idCasa);

    @Query("SELECT AVG(v.puntuacion) FROM Valoracion v WHERE v.reserva.casa.idCasa = :idCasa")
    Double getAveragePuntuacionByCasaId(@Param("idCasa") Long idCasa);
}
