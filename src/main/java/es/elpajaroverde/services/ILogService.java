package es.elpajaroverde.services;

import java.time.LocalDateTime;
import java.util.List;

import es.elpajaroverde.enums.TipoEvento;
import es.elpajaroverde.models.Log;
import es.elpajaroverde.models.Reserva;

public interface ILogService {
	
	//Usuario
	void registrarEvento(Reserva reserva, TipoEvento tipoEvento, String descripcion);

    void registrarEvento(TipoEvento tipoEvento, String descripcion);

    //Administrador
    Log buscarPorId(Long idLog);

    List<Log> listarLogsPorReserva(Long idReserva);

    List<Log> listarLogsPorTipoEvento(TipoEvento tipoEvento);

    List<Log> listarTodosLosLogs();

    void eliminarLogsAnterioresA(LocalDateTime fecha);
}
