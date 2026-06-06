package es.elpajaroverde.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.elpajaroverde.models.Casa;
import es.elpajaroverde.repositories.CasaRepository;
import es.elpajaroverde.services.ICasaService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class CasaServiceImpl implements ICasaService {

	private CasaRepository rep;
	
	public CasaServiceImpl(CasaRepository rep) {
		super();
		this.rep = rep;
	}

	@Transactional(readOnly = true)
	@Override
	public List<Casa> listarTodasLasCasas() {
		return rep.findAll();
	}

	@Transactional(readOnly = true)
	@Override
	public Casa buscarPorId(Long idCasa) {
		return rep.findById(idCasa)
				.orElseThrow(()-> new EntityNotFoundException("No existe una casa con el id: "+idCasa));
	}

	@Transactional
	@Override
	public Casa guardarCasa(Casa casa) {
		return rep.save(casa);

	}

	@Transactional
	@Override
	public void eliminarCasa(Long idCasa) {
		rep.deleteById(idCasa);

	}

	@Transactional(readOnly = true)
	@Override
	public boolean existeCasa(Long idCasa) {
		return rep.existsById(idCasa);
	}

}
