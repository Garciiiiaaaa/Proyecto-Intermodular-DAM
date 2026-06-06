package es.elpajaroverde.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.elpajaroverde.models.Valoracion;
import es.elpajaroverde.repositories.ValoracionRepository;
import es.elpajaroverde.services.IValoracionService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ValoracionServiceImpl implements IValoracionService{

	private ValoracionRepository rep;
	
	public ValoracionServiceImpl(ValoracionRepository rep) {
		this.rep = rep;
	}

	@Transactional
	@Override
	public Valoracion crearValoracion(Valoracion valoracion) {
		return rep.save(valoracion);
	}

	@Transactional(readOnly = true)
	@Override
	public Valoracion buscarPorReserva(Long idReserva) {
		return rep.findByReserva_IdReserva(idReserva)
				.orElseThrow(()-> new EntityNotFoundException("No se ha encontrado valoracion para la reserva con id: "+idReserva));
	}

	@Transactional(readOnly = true)
	@Override
	public List<Valoracion> listarValoracionesPorCasa(Long idCasa) {
		return rep.findByReserva_Casa_IdCasa(idCasa);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Valoracion> listarTodasLasValoraciones() {
		return rep.findAll();
	}

	@Transactional(readOnly = true)
	@Override
	public Double obtenerPuntuacionMediaPorCasa(Long idCasa) {
		return rep.getAveragePuntuacionByCasaId(idCasa);
	}

	@Transactional(readOnly = true)
	@Override
	public boolean existeValoracionParaReserva(Long idReserva) {
		return rep.findByReserva_IdReserva(idReserva).isPresent();
	}

	@Transactional(readOnly = true)
	@Override
	public List<Valoracion> listarUltimas(Integer num) {
		List<Valoracion> valoraciones = rep.findAll();
		List<Valoracion> resultado = new ArrayList<>();
		for (int i = valoraciones.size() - 1; i >= 0 && resultado.size() < num; i--) {
			resultado.add(valoraciones.get(i));
		}
		return resultado;
	}
}
