package es.elpajaroverde.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.elpajaroverde.models.Mensaje;
import es.elpajaroverde.repositories.MensajeRepository;
import es.elpajaroverde.services.IMensajeService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class MensajeServiceImpl implements IMensajeService {

	private MensajeRepository rep;
	
	public MensajeServiceImpl(MensajeRepository rep) {
		super();
		this.rep = rep;
	}

	@Transactional
	@Override
	public Mensaje enviarMensaje(Mensaje mensaje) {
		return rep.save(mensaje);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Mensaje> listarMensajesNoLeidos() {
		return rep.findByLeidoFalse();
	}

	@Transactional(readOnly = true)
	@Override
	public List<Mensaje> listarTodosLosMensajes() {
		return rep.findAll();
	}

	@Transactional(readOnly = true)
	@Override
	public Mensaje buscarPorId(Long idMensaje) {
		return rep.findById(idMensaje)
				.orElseThrow(()-> new EntityNotFoundException("No se ha encontrado ningun mensaje con id: "+idMensaje));
	}

	@Transactional
	@Override
	public void marcarComoLeido(Long idMensaje) {
		Mensaje mensaje = rep.findById(idMensaje)
		.orElseThrow(()-> new EntityNotFoundException("No se ha encontrado ningun mensaje con id: "+idMensaje));
		
		mensaje.setLeido(true);
		rep.save(mensaje);
	}

	@Transactional(readOnly = true)
	@Override
	public long contarMensajesNoLeidos() {
		return rep.countByLeidoFalse();
	}

}
