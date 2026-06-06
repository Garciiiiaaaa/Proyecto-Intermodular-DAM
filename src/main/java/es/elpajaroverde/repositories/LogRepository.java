package es.elpajaroverde.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import es.elpajaroverde.enums.TipoEvento;
import es.elpajaroverde.models.Log;


public interface LogRepository extends JpaRepository<Log, Long>{
	
    // Logs de una reserva ordenados por fecha
    List<Log> findByReserva_IdReservaOrderByFechaDesc(Long idReserva);

    // Logs por tipo de evento (ahora con enum)
    List<Log> findByTipoEvento(TipoEvento tipoEvento);

    // Logs generales sin reserva asociada
    List<Log> findByReservaIsNull();
    
    void deleteByFechaBefore(LocalDateTime fecha);
}
