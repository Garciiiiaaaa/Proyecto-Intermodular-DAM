package es.elpajaroverde.services.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.elpajaroverde.enums.TipoEvento;
import es.elpajaroverde.models.Log;
import es.elpajaroverde.models.Reserva;
import es.elpajaroverde.repositories.LogRepository;
import es.elpajaroverde.services.ILogService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class LogServiceImpl implements ILogService {

	private LogRepository rep;

	public LogServiceImpl(LogRepository rep) {
		super();
		this.rep = rep;
	}

	@Transactional
	@Override
	public void registrarEvento(Reserva reserva, TipoEvento tipoEvento, String descripcion) {
		Log newLog = new Log(reserva, tipoEvento, descripcion);
		rep.save(newLog);
	}

	@Transactional
	@Override
	public void registrarEvento(TipoEvento tipoEvento, String descripcion) {
		Log newLog = new Log(null, tipoEvento, descripcion);
		rep.save(newLog);
	}
	
	@Transactional(readOnly = true)
	@Override
	public Log buscarPorId(Long idLog) {
		return rep.findById(idLog)  		
				.orElseThrow(()->new EntityNotFoundException("No se ha encontrado log con id: "+idLog));
	}

	@Transactional(readOnly = true)
	@Override
	public List<Log> listarLogsPorReserva(Long idReserva) {
		return rep.findByReserva_IdReservaOrderByFechaDesc(idReserva);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Log> listarLogsPorTipoEvento(TipoEvento tipoEvento) {
		return rep.findByTipoEvento(tipoEvento);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Log> listarTodosLosLogs() {
		return rep.findAll();
	}

	@Transactional
	@Override
	public void eliminarLogsAnterioresA(LocalDateTime fecha) {
		rep.deleteByFechaBefore(fecha);
	}

}
